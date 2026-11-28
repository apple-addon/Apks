package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8535l;
import ai.C8543t;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import p201J9.InterfaceC2854a;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11172z {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f40839h = 0;

    /* JADX INFO: renamed from: a */
    public final C23408a f40840a;

    /* JADX INFO: renamed from: b */
    public final MediaEntity f40841b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2854a f40842c;

    /* JADX INFO: renamed from: e */
    public PlaylistSuggestionData f40844e;

    /* JADX INFO: renamed from: d */
    public final C8348c f40843d = C8349d.m10877a();

    /* JADX INFO: renamed from: f */
    public final InterfaceC24474a f40845f = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();

    /* JADX INFO: renamed from: g */
    public final C8543t f40846g = C8535l.m11031b(new C11170x(0));

    static {
        C19965G.f64588a.mo26494b(C11172z.class).mo26515i();
    }

    public C11172z(C23408a c23408a, MediaEntity mediaEntity, InterfaceC2854a interfaceC2854a) {
        this.f40840a = c23408a;
        this.f40841b = mediaEntity;
        this.f40842c = interfaceC2854a;
    }

    /* JADX INFO: renamed from: a */
    public final MutableLiveData<List<MediaEntity>> m15598a() {
        return (MutableLiveData) this.f40846g.getValue();
    }
}
