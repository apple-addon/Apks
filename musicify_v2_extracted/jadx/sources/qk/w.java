package qk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f74648a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b errorCode) {
        super("stream was reset: " + errorCode);
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        this.f74648a = errorCode;
    }
}
