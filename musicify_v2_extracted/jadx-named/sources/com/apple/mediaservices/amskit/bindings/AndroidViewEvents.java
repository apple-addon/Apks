package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AndroidViewEvents extends Pointer {
    static {
        Loader.load();
    }

    @ByRef
    @WeakHandle
    @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"})
    @Const
    public native AndroidViewEvents getTarget();

    public native void viewDidAppear(@Cast({"bool"}) boolean z10);

    public native void viewDidDisappear(@Cast({"bool"}) boolean z10);

    public native void viewSafeAreaInsetsDidChange();

    public native void viewWillAppear(@Cast({"bool"}) boolean z10);

    public native void viewWillDisappear(@Cast({"bool"}) boolean z10);
}
