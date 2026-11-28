package p600d9;

import p758m2.C20565g;

/* JADX INFO: renamed from: d9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC18066a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f58170a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f58171b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f58172c;

    public /* synthetic */ RunnableC18066a(int i10, int i11, Object obj) {
        this.f58170a = i11;
        this.f58172c = obj;
        this.f58171b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58170a) {
            case 0:
                ((C18069d) this.f58172c).f58180v.m13491q0(this.f58171b);
                break;
            default:
                ((C20565g.c) this.f58172c).mo27115b(this.f58171b);
                break;
        }
    }
}
