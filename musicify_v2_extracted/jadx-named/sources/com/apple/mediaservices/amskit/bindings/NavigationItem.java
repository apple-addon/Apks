package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class NavigationItem extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public enum BackgroundStyle {
        _default((byte) 0),
        transparent((byte) 1);

        public final byte value;

        BackgroundStyle(byte b10) {
            this.value = b10;
        }

        public BackgroundStyle intern() {
            for (BackgroundStyle backgroundStyle : values()) {
                if (backgroundStyle.value == this.value) {
                    return backgroundStyle;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        BackgroundStyle(BackgroundStyle backgroundStyle) {
            this.value = backgroundStyle.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum LargeTitleDisplayMode {
        automatic((byte) 0),
        always((byte) 1),
        never((byte) 2);

        public final byte value;

        LargeTitleDisplayMode(byte b10) {
            this.value = b10;
        }

        public LargeTitleDisplayMode intern() {
            for (LargeTitleDisplayMode largeTitleDisplayMode : values()) {
                if (largeTitleDisplayMode.value == this.value) {
                    return largeTitleDisplayMode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        LargeTitleDisplayMode(LargeTitleDisplayMode largeTitleDisplayMode) {
            this.value = largeTitleDisplayMode.value;
        }
    }

    static {
        Loader.load();
    }

    public NavigationItem(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @SharedPtr
    public static native NavigationItem make();

    @ByVal
    public native ViewAction getBackAction();

    @ByRef
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    @Const
    public native IBarButtonItem getBackBarButtonItem();

    @Cast({"AMSCore::NavigationItem::BackgroundStyle"})
    public native byte getBackgroundStyle();

    @ByRef
    @Const
    public native ViewAction getDismissAction();

    @Cast({"bool"})
    public native boolean getHidesBackButton();

    @Cast({"AMSCore::NavigationItem::LargeTitleDisplayMode"})
    public native byte getLargeTitleDisplayMode();

    @ByRef
    @Const
    public native IBarButtonItemVector getLeftBarButtonItems();

    @ByRef
    @Const
    public native IBarButtonItemVector getRightBarButtonItems();

    @StdString
    public native BytePointer getTitle();

    public native void setBackAction(@ByVal ViewAction viewAction);

    public native void setBackBarButtonItem(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"}) @SharedPtr IBarButtonItem iBarButtonItem);

    public native void setBackgroundStyle(@Cast({"AMSCore::NavigationItem::BackgroundStyle"}) byte b10);

    public native void setDismissHandler(@ByVal ViewAction viewAction);

    public native void setHidesBackButton(@Cast({"bool"}) boolean z10);

    public native void setLargeTitleDisplayMode(@Cast({"AMSCore::NavigationItem::LargeTitleDisplayMode"}) byte b10);

    public native void setLeftBarButtonItems(@ByVal IBarButtonItemVector iBarButtonItemVector);

    public native void setRightBarButtonItems(@ByVal IBarButtonItemVector iBarButtonItemVector);

    public native void setTitle(@StdString String str);

    public native void setTitle(@StdString BytePointer bytePointer);
}
