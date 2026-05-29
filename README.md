# Homepage - Home Server WebView App

A simple, lightweight Android application that turns your home server dashboard (or any website) into a native-like Android app using a fullscreen WebView.

## Purpose

I created this app because the services running on my home server did not support **Progressive Web Apps (PWA)**, and I didn't want to keep opening them in a regular browser with the visible URL bar and browser controls.

This app provides a clean, fullscreen experience with easy access to settings and navigation - just like a dedicated native application.

## Features

- **Fullscreen WebView** - Browser-like experience without browser UI
- **Custom Home URL** - Set and change your home server address anytime
- **Full Navigation Support** - Click links and navigate freely within the WebView
- **Floating Action Button** - Quick access to "Go Home" and "Settings"
- **Dynamic Theme** - Automatically matches the status bar color to your website's theme (if `theme-color` meta tag is present)
- **Offline Caching** - Actually I commented that part out
- **Back Button Support** - Proper Android back navigation
- **Clean & Minimal UI**

## Screenshots

![](./preview.png)

## Installation

1. Download the latest `app-debug.apk` or `app-release.apk` from the Releases section.
2. Transfer the APK to your Android phone.
3. Enable "Install from unknown sources" and install the app.
4. Open the app, go to **Settings** via the floating button, and set your home server URL.

## How to Use

1. Launch the app
2. Tap the **floating button** (bottom right)
3. Select **Settings** and enter your home server address (e.g. `https://192.168.1.100:8123`)
4. Tap **Go Home** to load your dashboard
5. Enjoy a clean, fullscreen experience

## Tech Stack

- Kotlin
- Android Jetpack (View Binding)
- WebView with caching support
- Material Design 3

## Why Not Just Use Chrome?

- U probably should just use Chrome

## Author

**Filip Izydorczyk**

Created for personal use to access my home server services more conveniently.
