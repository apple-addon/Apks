package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.FPDIInterface;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p104ee.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f43104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43105c;

    public b(String str, p139g7.d connector, j fpdiConnector) {
        l.g(connector, "connector");
        l.g(fpdiConnector, "fpdiConnector");
        this.f43103a = connector;
        this.f43104b = fpdiConnector;
        this.f43105c = b.class.getSimpleName();
    }

    public final byte[] a(FPDIInterface.FPDIContextRef session, byte[] bArr) {
        l.g(session, "session");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FPDIInterface.Companion companion = FPDIInterface.f43123a;
        H1.a.n(companion.FPDISign(session, bArr, bArr.length, bytePointer, intPointer));
        byte[] bArrF = Pb.e.f(bytePointer, intPointer.get());
        companion.FPDIDataDestroy(bytePointer);
        return bArrF;
    }
}
