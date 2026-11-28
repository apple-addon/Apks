package p839qk;

import java.io.IOException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: qk.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22893w extends IOException {

    /* JADX INFO: renamed from: a */
    public final EnumC22872b f76366a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22893w(EnumC22872b errorCode) {
        super("stream was reset: " + errorCode);
        C19981l.m26525g(errorCode, "errorCode");
        this.f76366a = errorCode;
    }
}
