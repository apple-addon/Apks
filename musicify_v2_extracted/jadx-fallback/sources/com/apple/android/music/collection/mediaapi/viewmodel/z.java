package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f39661h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f39662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f39663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.a f39664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f39665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData f39666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p455w9.InterfaceC6589a f39667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f39668g;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.z> r1 = com.apple.android.music.collection.mediaapi.viewmodel.z.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public z(p413u3.a r1, com.apple.android.music.mediaapi.models.MediaEntity r2, J9.a r3) {
            r0 = this;
            r0.<init>()
            r0.f39662a = r1
            r0.f39663b = r2
            r0.f39664c = r3
            Zj.c r1 = Zj.d.a()
            r0.f39665d = r1
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r1 = r1.getMediaApiWithHTTPCache()
            r0.f39667f = r1
            com.apple.android.music.collection.mediaapi.viewmodel.x r1 = new com.apple.android.music.collection.mediaapi.viewmodel.x
            r2 = 0
            r1.<init>(r2)
            ai.t r1 = p020ai.l.b(r1)
            r0.f39668g = r1
            return
    }

    public final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> a() {
            r0 = this;
            ai.t r0 = r0.f39668g
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }
}
