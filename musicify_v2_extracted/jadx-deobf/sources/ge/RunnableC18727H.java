package ge;

import be.C9986e;
import java.util.Objects;

/* JADX INFO: renamed from: ge.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC18727H implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18729J f60294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f60295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60296c;

    public RunnableC18727H(BinderC18728I binderC18728I, C18729J c18729j, String str, String str2) {
        this.f60294a = c18729j;
        this.f60295b = str;
        this.f60296c = str2;
        Objects.requireNonNull(binderC18728I);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9986e.d dVar;
        C18729J c18729j = this.f60294a;
        synchronized (c18729j.f60305i0) {
            dVar = (C9986e.d) c18729j.f60305i0.get(this.f60295b);
        }
        if (dVar == null) {
            C18729J.f60300y0.m24856a("Discarded message for unknown namespace '%s'", this.f60295b);
        } else {
            C18729J c18729j2 = this.f60294a;
            dVar.onMessageReceived(c18729j2.f60303g0, this.f60295b, this.f60296c);
        }
    }
}
