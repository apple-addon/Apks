package Rb;

import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f17056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f17058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f17059d;

    public v(p308oi.a aVar, String str, p308oi.a aVar2, N8.d dVar) {
        this.f17056a = aVar;
        this.f17057b = str;
        this.f17058c = aVar2;
        this.f17059d = dVar;
    }

    @Override // p506z0.Q
    public final void dispose() {
        String str = this.f17057b;
        N8.d dVar = this.f17059d;
        try {
            this.f17058c.invoke();
        } finally {
            dVar.l(str);
        }
    }
}
