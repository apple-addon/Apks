package com.apple.android.music.library3;

import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.C9180n;
import bi.C10075n;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryMainTabKt$RecentItem$1$1", m24904f = "LibraryMainTab.kt", m24905l = {C13449BR.networkBadgeUrl, C13449BR.onHeaderClickListener, 317}, m24906m = "invokeSuspend")
public final class C12900L0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f45603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f45604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f45605c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f45606d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LibraryViewModel f45607e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<String> f45608f;

    /* JADX INFO: renamed from: com.apple.android.music.library3.L0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<String> f45609a;

        public a(InterfaceC25623t0<String> interfaceC25623t0) {
            this.f45609a = interfaceC25623t0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            String str = (String) C10075n.m14359S((String[]) obj);
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    this.f45609a.setValue(str);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12900L0(MediaEntity mediaEntity, String str, Context context, LibraryViewModel libraryViewModel, InterfaceC25623t0<String> interfaceC25623t0, Continuation<? super C12900L0> continuation) {
        super(2, continuation);
        this.f45604b = mediaEntity;
        this.f45605c = str;
        this.f45606d = context;
        this.f45607e = libraryViewModel;
        this.f45608f = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12900L0(this.f45604b, this.f45605c, this.f45606d, this.f45607e, this.f45608f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12900L0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        if (r9 == r0) goto L47;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Set<ArtworkVariantType> setKeySet;
        ArtworkVariantType artworkVariantType;
        Object objCollect;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f45603a;
        InterfaceC25623t0<String> interfaceC25623t0 = this.f45608f;
        MediaEntity mediaEntity = this.f45604b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f45603a = 1;
            C7858c c7858c = C4087Y.f13770a;
            obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C12973c1(mediaEntity, this.f45606d, this.f45605c, null), this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else if (i10 == 2) {
            C8541r.m11034b(obj);
            DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView((CollectionItemView) obj);
            EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
            setKeySet = mediaEntity.getAllArtworkTokens().keySet();
            artworkVariantType = ArtworkVariantType.PORTRAIT;
            if (setKeySet.contains(artworkVariantType) || setKeySet.contains(ArtworkVariantType.DEFAULT)) {
                artworkVariantType = ArtworkVariantType.DEFAULT;
            }
            enumC11551N.m15831x(delegatingCollectionItemView, artworkVariantType);
            delegatingCollectionItemView.notifyInitialImageUrl();
            InterfaceC4864g interfaceC4864gM12818a = C9180n.m12818a(delegatingCollectionItemView.getLiveImageUrls());
            a aVar = new a(interfaceC25623t0);
            this.f45603a = 3;
            objCollect = interfaceC4864gM12818a.collect(new C4853a0.a(aVar), this);
            if (objCollect != enumC18475a) {
                objCollect = Unit.f64582a;
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            interfaceC25623t0.setValue(str);
            return Unit.f64582a;
        }
        String value = interfaceC25623t0.getValue();
        if (value != null && value.length() != 0) {
            return Unit.f64582a;
        }
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
        if (collectionItemView == null) {
            return Unit.f64582a;
        }
        this.f45603a = 2;
        obj = C13039v0.m16783l(mediaEntity, collectionItemView, this.f45607e, this);
        if (obj != enumC18475a) {
            DelegatingCollectionItemView delegatingCollectionItemView2 = new DelegatingCollectionItemView((CollectionItemView) obj);
            EnumC11551N enumC11551N2 = EnumC11551N.INSTANCE;
            setKeySet = mediaEntity.getAllArtworkTokens().keySet();
            artworkVariantType = ArtworkVariantType.PORTRAIT;
            if (setKeySet.contains(artworkVariantType)) {
                artworkVariantType = ArtworkVariantType.DEFAULT;
            } else {
                artworkVariantType = ArtworkVariantType.DEFAULT;
            }
            enumC11551N2.m15831x(delegatingCollectionItemView2, artworkVariantType);
            delegatingCollectionItemView2.notifyInitialImageUrl();
            InterfaceC4864g interfaceC4864gM12818a2 = C9180n.m12818a(delegatingCollectionItemView2.getLiveImageUrls());
            a aVar2 = new a(interfaceC25623t0);
            this.f45603a = 3;
            objCollect = interfaceC4864gM12818a2.collect(new C4853a0.a(aVar2), this);
            if (objCollect != enumC18475a) {
                objCollect = Unit.f64582a;
            }
        }
        return enumC18475a;
    }
}
