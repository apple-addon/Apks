package com.apple.android.music.library3;

import Qj.InterfaceC1833h;
import android.content.Context;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryMainTabKt$RecentItem$1$1", f = "LibraryMainTab.kt", l = {BR.networkBadgeUrl, BR.onHeaderClickListener, 317}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f44376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f44377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LibraryViewModel f44378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f44379f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f44380a;

        public a(InterfaceC7000t0<String> interfaceC7000t0) {
            this.f44380a = interfaceC7000t0;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            String str = (String) p042bi.n.S((String[]) obj);
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    this.f44380a.setValue(str);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(MediaEntity mediaEntity, String str, Context context, LibraryViewModel libraryViewModel, InterfaceC7000t0<String> interfaceC7000t0, Continuation<? super L0> continuation) {
        super(2, continuation);
        this.f44375b = mediaEntity;
        this.f44376c = str;
        this.f44377d = context;
        this.f44378e = libraryViewModel;
        this.f44379f = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L0(this.f44375b, this.f44376c, this.f44377d, this.f44378e, this.f44379f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((L0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        if (r9 == r0) goto L47;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Exception {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f44374a
            z0.t0<java.lang.String> r2 = r9.f44379f
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r9.f44375b
            if (r1 == 0) goto L29
            if (r1 == r6) goto L25
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            p020ai.r.b(r10)
            goto Lc5
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L21:
            p020ai.r.b(r10)
            goto L7b
        L25:
            p020ai.r.b(r10)
            goto L43
        L29:
            p020ai.r.b(r10)
            r9.f44374a = r6
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            com.apple.android.music.library3.c1 r1 = new com.apple.android.music.library3.c1
            android.content.Context r6 = r9.f44377d
            java.lang.String r8 = r9.f44376c
            r1.<init>(r7, r6, r8, r3)
            java.lang.Object r10 = Nj.C1699g.f(r10, r1, r9)
            if (r10 != r0) goto L43
            goto Lc4
        L43:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L54
            int r1 = r10.length()
            if (r1 != 0) goto L4e
            goto L54
        L4e:
            r2.setValue(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L54:
            java.lang.Object r10 = r2.getValue()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L66
            int r10 = r10.length()
            if (r10 != 0) goto L63
            goto L66
        L63:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L66:
            r10 = 0
            com.apple.android.music.model.CollectionItemView r10 = r7.toCollectionItemView(r3, r10)
            if (r10 != 0) goto L70
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L70:
            r9.f44374a = r5
            com.apple.android.music.library2.LibraryViewModel r1 = r9.f44378e
            java.io.Serializable r10 = com.apple.android.music.library3.C3716v0.l(r7, r10, r1, r9)
            if (r10 != r0) goto L7b
            goto Lc4
        L7b:
            com.apple.android.music.model.CollectionItemView r10 = (com.apple.android.music.model.CollectionItemView) r10
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r1.<init>(r10)
            com.apple.android.music.common.N r10 = com.apple.android.music.common.N.INSTANCE
            java.util.Map r3 = r7.getAllArtworkTokens()
            java.util.Set r3 = r3.keySet()
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            boolean r6 = r3.contains(r5)
            if (r6 == 0) goto L9d
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            boolean r3 = r3.contains(r6)
            if (r3 != 0) goto L9d
            goto L9f
        L9d:
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        L9f:
            r10.x(r1, r5)
            r1.notifyInitialImageUrl()
            androidx.lifecycle.H r10 = r1.getLiveImageUrls()
            Qj.g r10 = androidx.lifecycle.C2916n.a(r10)
            com.apple.android.music.library3.L0$a r1 = new com.apple.android.music.library3.L0$a
            r1.<init>(r2)
            r9.f44374a = r4
            Qj.a0$a r2 = new Qj.a0$a
            r2.<init>(r1)
            java.lang.Object r9 = r10.collect(r2, r9)
            if (r9 != r0) goto Lc0
            goto Lc2
        Lc0:
            kotlin.Unit r9 = kotlin.Unit.f62964a
        Lc2:
            if (r9 != r0) goto Lc5
        Lc4:
            return r0
        Lc5:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library3.L0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
