package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IViewEvents extends Pointer {
    static {
        Loader.load();
    }

    public IViewEvents(Pointer pointer) {
        super(pointer);
    }

    public native void viewDidAppear(@Cast({"bool"}) boolean z10);

    public native void viewDidDisappear(@Cast({"bool"}) boolean z10);

    public native void viewSafeAreaInsetsDidChange();

    public native void viewWillAppear(@Cast({"bool"}) boolean z10);

    public native void viewWillDisappear(@Cast({"bool"}) boolean z10);
}
