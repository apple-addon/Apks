package p312p1;

import T0.J;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: p1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5674o extends n implements l<J, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67958a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5674o(int i10) {
        super(1);
        this.f67958a = i10;
    }

    @Override // p308oi.l
    public final Boolean invoke(J j10) {
        return Boolean.valueOf(j10.v(this.f67958a));
    }
}
