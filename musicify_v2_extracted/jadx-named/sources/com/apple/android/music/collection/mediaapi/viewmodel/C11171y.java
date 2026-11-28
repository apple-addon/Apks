package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p537Zj.C8348c;
import p721jk.C19573B;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SuggestedSongRepo$getSuggestedSongsForPlaylist$1", m24904f = "SuggestedSongsRepo.kt", m24905l = {61, 101}, m24906m = "invokeSuspend")
public final class C11171y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public ArrayList f40830a;

    /* JADX INFO: renamed from: b */
    public ArrayList f40831b;

    /* JADX INFO: renamed from: c */
    public C8348c f40832c;

    /* JADX INFO: renamed from: d */
    public C11172z f40833d;

    /* JADX INFO: renamed from: e */
    public int f40834e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11172z f40835f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f40836g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C19573B f40837h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f40838j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11171y(C11172z c11172z, LinkedHashMap linkedHashMap, C19573B c19573b, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.f40835f = c11172z;
        this.f40836g = linkedHashMap;
        this.f40837h = c19573b;
        this.f40838j = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19573B c19573b = this.f40837h;
        return new C11171y(this.f40835f, this.f40836g, c19573b, this.f40838j, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11171y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayListM14428O0;
        ArrayList arrayList;
        C8348c c8348c;
        MediaEntity[] data;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40834e;
        C11172z c11172z = this.f40835f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC24474a interfaceC24474a = c11172z.f40845f;
            this.f40834e = 1;
            obj = interfaceC24474a.mo30628p(this.f40836g, this.f40837h, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11172z = this.f40833d;
            c8348c = this.f40832c;
            arrayListM14428O0 = this.f40831b;
            arrayList = this.f40830a;
            C8541r.m11034b(obj);
        }
        if (arrayList != null) {
            try {
                arrayListM14428O0.addAll(arrayList);
            } finally {
                c8348c.mo10874b(null);
            }
        }
        int i11 = C11172z.f40839h;
        c11172z.m15598a().postValue(arrayListM14428O0);
        Unit unit = Unit.f64582a;
        return Unit.f64582a;
        MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = (MediaApiSuggestedEntitiesResponse) obj;
        if (mediaApiSuggestedEntitiesResponse != null) {
            int i12 = C11172z.f40839h;
            if (mediaApiSuggestedEntitiesResponse.getSuggestedEntities() != null) {
                MediaApiResponse suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                ArrayList arrayListM14382p0 = (suggestedEntities == null || (data = suggestedEntities.getData()) == null) ? null : C10075n.m14382p0(data);
                if (!this.f40838j) {
                    List<MediaEntity> value = c11172z.m15598a().getValue();
                    arrayListM14428O0 = value != null ? C10083v.m14428O0(value) : new ArrayList();
                    this.f40830a = arrayListM14382p0;
                    this.f40831b = arrayListM14428O0;
                    C8348c c8348c2 = c11172z.f40843d;
                    this.f40832c = c8348c2;
                    this.f40833d = c11172z;
                    this.f40834e = 2;
                    if (c8348c2.mo10873a(this) != enumC18475a) {
                        arrayList = arrayListM14382p0;
                        c8348c = c8348c2;
                        if (arrayList != null) {
                            arrayListM14428O0.addAll(arrayList);
                        }
                        int i13 = C11172z.f40839h;
                        c11172z.m15598a().postValue(arrayListM14428O0);
                        Unit unit2 = Unit.f64582a;
                    }
                    return enumC18475a;
                }
                c11172z.m15598a().postValue(arrayListM14382p0);
                PlaylistSuggestionData playlistSuggestionData = c11172z.f40844e;
                if (playlistSuggestionData != null) {
                    playlistSuggestionData.clearSuggestionsData();
                }
            }
        }
        return Unit.f64582a;
    }
}
