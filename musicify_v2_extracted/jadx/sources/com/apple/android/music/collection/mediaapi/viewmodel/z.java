package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import java.util.List;
import kotlin.jvm.internal.G;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f39661h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f39662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaEntity f39663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.a f39664c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PlaylistSuggestionData f39666e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f39665d = Zj.d.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC6589a f39667f = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f39668g = p020ai.l.b(new x(0));

    static {
        G.f62970a.b(z.class).i();
    }

    public z(p413u3.a aVar, MediaEntity mediaEntity, J9.a aVar2) {
        this.f39662a = aVar;
        this.f39663b = mediaEntity;
        this.f39664c = aVar2;
    }

    public final MutableLiveData<List<MediaEntity>> a() {
        return (MutableLiveData) this.f39668g.getValue();
    }
}
