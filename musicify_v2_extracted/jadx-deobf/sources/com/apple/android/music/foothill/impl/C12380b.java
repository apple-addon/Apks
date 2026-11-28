package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.FPDIInterface;
import ee.C18289j;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p152H1.C1865a;
import p326Pb.C4603e;
import p655g7.C18686d;

/* JADX INFO: renamed from: com.apple.android.music.foothill.impl.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12380b {

    /* JADX INFO: renamed from: a */
    public final C18686d f44317a;

    /* JADX INFO: renamed from: b */
    public final C18289j f44318b;

    /* JADX INFO: renamed from: c */
    public final String f44319c;

    public C12380b(String str, C18686d connector, C18289j fpdiConnector) {
        C19981l.m26525g(connector, "connector");
        C19981l.m26525g(fpdiConnector, "fpdiConnector");
        this.f44317a = connector;
        this.f44318b = fpdiConnector;
        this.f44319c = C12380b.class.getSimpleName();
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m16342a(FPDIInterface.FPDIContextRef session, byte[] bArr) {
        C19981l.m26525g(session, "session");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FPDIInterface.Companion companion = FPDIInterface.f44337a;
        C1865a.m3098n(companion.FPDISign(session, bArr, bArr.length, bytePointer, intPointer));
        byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
        companion.FPDIDataDestroy(bytePointer);
        return bArrM6905f;
    }
}
