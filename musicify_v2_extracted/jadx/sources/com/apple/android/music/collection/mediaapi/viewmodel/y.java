package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SuggestedSongRepo$getSuggestedSongsForPlaylist$1", f = "SuggestedSongsRepo.kt", l = {61, 101}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f39652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f39653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f39654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f39655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f39657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f39658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jk.B f39659h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f39660j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, LinkedHashMap linkedHashMap, jk.B b10, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.f39657f = zVar;
        this.f39658g = linkedHashMap;
        this.f39659h = b10;
        this.f39660j = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        jk.B b10 = this.f39659h;
        return new y(this.f39657f, this.f39658g, b10, this.f39660j, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayListO0;
        ArrayList arrayList;
        Zj.c cVar;
        MediaEntity[] data;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39656e;
        z zVar = this.f39657f;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC6589a interfaceC6589a = zVar.f39667f;
            this.f39656e = 1;
            obj = interfaceC6589a.p(this.f39658g, this.f39659h, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            p020ai.r.b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zVar = this.f39655d;
            cVar = this.f39654c;
            arrayListO0 = this.f39653b;
            arrayList = this.f39652a;
            p020ai.r.b(obj);
        }
        if (arrayList != null) {
            try {
                arrayListO0.addAll(arrayList);
            } finally {
                cVar.b(null);
            }
        }
        int i11 = z.f39661h;
        zVar.a().postValue(arrayListO0);
        Unit unit = Unit.f62964a;
        return Unit.f62964a;
        MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = (MediaApiSuggestedEntitiesResponse) obj;
        if (mediaApiSuggestedEntitiesResponse != null) {
            int i12 = z.f39661h;
            if (mediaApiSuggestedEntitiesResponse.getSuggestedEntities() != null) {
                MediaApiResponse suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                ArrayList arrayListP0 = (suggestedEntities == null || (data = suggestedEntities.getData()) == null) ? null : p042bi.n.p0(data);
                if (!this.f39660j) {
                    List<MediaEntity> value = zVar.a().getValue();
                    arrayListO0 = value != null ? p042bi.v.O0(value) : new ArrayList();
                    this.f39652a = arrayListP0;
                    this.f39653b = arrayListO0;
                    Zj.c cVar2 = zVar.f39665d;
                    this.f39654c = cVar2;
                    this.f39655d = zVar;
                    this.f39656e = 2;
                    if (cVar2.a(this) != aVar) {
                        arrayList = arrayListP0;
                        cVar = cVar2;
                        if (arrayList != null) {
                            arrayListO0.addAll(arrayList);
                        }
                        int i13 = z.f39661h;
                        zVar.a().postValue(arrayListO0);
                        Unit unit2 = Unit.f62964a;
                    }
                    return aVar;
                }
                zVar.a().postValue(arrayListP0);
                PlaylistSuggestionData playlistSuggestionData = zVar.f39666e;
                if (playlistSuggestionData != null) {
                    playlistSuggestionData.clearSuggestionsData();
                }
            }
        }
        return Unit.f62964a;
    }
}
