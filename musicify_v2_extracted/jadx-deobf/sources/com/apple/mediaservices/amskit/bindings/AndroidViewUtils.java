package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\u0007\bB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 ¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Wrapper", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Properties(inherit = {NativeLibraryConfig.class})
public final class AndroidViewUtils extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\bH\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\tH\u0083 J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fJ\u000e\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fJ\u000e\u0010\n\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0011J\u000e\u0010\n\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0016J\u000e\u0010\n\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;", "", "<init>", "()V", "getView", "view", "Lcom/apple/mediaservices/amskit/bindings/IView;", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "Lcom/apple/mediaservices/amskit/bindings/IWindowScene;", "getInternalView", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/bindings/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/bindings/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @Raw(withEnv = true)
        private final Object getView(@ByVal @SharedPtr IView view) {
            return AndroidViewUtils.getView(view);
        }

        public final com.apple.mediaservices.amskit.webcontainers.INavigationBar getInternalView(INavigationBar view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.INavigationBar) {
                return (com.apple.mediaservices.amskit.webcontainers.INavigationBar) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        private Companion() {
        }

        @Raw(withEnv = true)
        private final Object getView(@ByVal @SharedPtr IViewColor view) {
            return AndroidViewUtils.getView(view);
        }

        @Raw(withEnv = true)
        private final Object getView(@ByVal @SharedPtr IWindow view) {
            return AndroidViewUtils.getView(view);
        }

        @Raw(withEnv = true)
        private final Object getView(@ByVal @SharedPtr IWindowScene view) {
            return AndroidViewUtils.getView(view);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IView getInternalView(IView view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IView) {
                return (com.apple.mediaservices.amskit.webcontainers.IView) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWebView getInternalView(IWebView view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IWebView) {
                return (com.apple.mediaservices.amskit.webcontainers.IWebView) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.INavigationView getInternalView(INavigationView view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.INavigationView) {
                return (com.apple.mediaservices.amskit.webcontainers.INavigationView) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IViewColor getInternalView(IViewColor view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IViewColor) {
                return (com.apple.mediaservices.amskit.webcontainers.IViewColor) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWindow getInternalView(IWindow view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IWindow) {
                return (com.apple.mediaservices.amskit.webcontainers.IWindow) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWindowScene getInternalView(IWindowScene view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IWindowScene) {
                return (com.apple.mediaservices.amskit.webcontainers.IWindowScene) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IBarButtonItem getInternalView(IBarButtonItem view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IBarButtonItem) {
                return (com.apple.mediaservices.amskit.webcontainers.IBarButtonItem) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }

        public final com.apple.mediaservices.amskit.webcontainers.IWebContainerView getInternalView(IWebContainerView view) {
            C19981l.m26525g(view, "view");
            Object view2 = getView(view);
            if (view2 instanceof com.apple.mediaservices.amskit.webcontainers.IWebContainerView) {
                return (com.apple.mediaservices.amskit.webcontainers.IWebContainerView) view2;
            }
            throw new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "view is not instance of IView", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidViewUtils() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Raw(withEnv = true)
    public static final native Object getView(@ByVal @SharedPtr IView iView);

    /* JADX INFO: Access modifiers changed from: private */
    @Raw(withEnv = true)
    public static final native Object getView(@ByVal @SharedPtr IViewColor iViewColor);

    /* JADX INFO: Access modifiers changed from: private */
    @Raw(withEnv = true)
    public static final native Object getView(@ByVal @SharedPtr IWindow iWindow);

    /* JADX INFO: Access modifiers changed from: private */
    @Raw(withEnv = true)
    public static final native Object getView(@ByVal @SharedPtr IWindowScene iWindowScene);

    @ByVal
    @Namespace("AMSCore::AndroidView")
    @Virtual(true)
    @StdMove("AMSCore::AndroidViewUtils::Wrapper")
    public final native Wrapper getJVMView();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u000eH\u0083 ¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "obj", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindow;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "(Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;)V", "allocate", "", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Wrapper extends Pointer {
        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IView obj) {
            C19981l.m26525g(obj, "obj");
            allocate(obj);
        }

        @Raw(withEnv = true)
        private final native void allocate(Object obj);

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IViewColor obj) {
            C19981l.m26525g(obj, "obj");
            allocate(obj);
        }

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IWindow obj) {
            C19981l.m26525g(obj, "obj");
            allocate(obj);
        }

        public Wrapper(com.apple.mediaservices.amskit.webcontainers.IWindowScene obj) {
            C19981l.m26525g(obj, "obj");
            allocate(obj);
        }
    }

    public AndroidViewUtils(Pointer pointer) {
        super(pointer);
    }

    public /* synthetic */ AndroidViewUtils(Pointer pointer, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : pointer);
    }
}
