package p071D5;

import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: renamed from: D5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0788e implements InterfaceC0792i {

    /* JADX INFO: renamed from: a */
    public static final String[] f2667a = new String[0];

    @Override // p071D5.InterfaceC0792i
    /* JADX INFO: renamed from: a */
    public final String[] mo1450a() {
        return f2667a;
    }

    @Override // p071D5.InterfaceC0792i
    public final WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
