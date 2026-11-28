package ge;

import java.util.Objects;

/* JADX INFO: renamed from: ge.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC18725F implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18729J f60289a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60290b;

    public RunnableC18725F(BinderC18728I binderC18728I, C18729J c18729j, int i10) {
        this.f60289a = c18729j;
        this.f60290b = i10;
        Objects.requireNonNull(binderC18728I);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18729J c18729j = this.f60289a;
        c18729j.f60304h0.onApplicationDisconnected(this.f60290b);
    }
}
