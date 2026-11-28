package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$loadDataFromRepo$4$1$1", m24904f = "AlbumViewModel.kt", m24905l = {C13449BR.queueItem}, m24906m = "invokeSuspend")
public final class C11151e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AlbumViewModel f40797c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11151e(List<? extends MediaEntity> list, AlbumViewModel albumViewModel, Continuation<? super C11151e> continuation) {
        super(2, continuation);
        this.f40796b = list;
        this.f40797c = albumViewModel;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11151e(this.f40796b, this.f40797c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11151e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40795a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = AlbumViewModel.TAG;
                this.f40796b.size();
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return Unit.f64582a;
                }
                Album data = this.f40797c.getData();
                AbstractC25927m<SVMediaError> abstractC25927mM15139u0 = ((C10503a) mediaLibraryM15114d0).m15139u0(C3651d.m5646a(data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null));
                this.f40795a = 1;
                obj = C15515P0.m19376a(abstractC25927mM15139u0, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26522d(obj);
        } catch (Exception e10) {
            String unused2 = AlbumViewModel.TAG;
            e10.getMessage();
        }
        return Unit.f64582a;
    }
}
