package p814p7;

import ai.C8541r;
import androidx.paging.AbstractC9315e0;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: renamed from: p7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21533f extends AbstractC9315e0<MediaEntity> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f69840f = 0;

    /* JADX INFO: renamed from: c */
    public final List<MediaEntity> f69841c;

    /* JADX INFO: renamed from: d */
    public final C23408a f69842d;

    /* JADX INFO: renamed from: e */
    public C4059J0 f69843e;

    /* JADX INFO: renamed from: p7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistSearchPositionalPagingDataSource$loadInitial$1", m24904f = "PlaylistSearchPositionalPagingDataSource.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC9315e0.a<MediaEntity> f69845b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9315e0.a<MediaEntity> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f69845b = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C21533f.this.new a(this.f69845b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C21533f c21533f = C21533f.this;
            c21533f.f69841c.size();
            ArrayList arrayListM14428O0 = C10083v.m14428O0(c21533f.f69841c);
            this.f69845b.mo13195a(arrayListM14428O0.size(), arrayListM14428O0);
            return Unit.f64582a;
        }
    }

    public C21533f(List entities, C23408a scope) {
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(scope, "scope");
        this.f69841c = entities;
        this.f69842d = scope;
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<MediaEntity> aVar) {
        C4059J0 c4059j0;
        C4059J0 c4059j1 = this.f69843e;
        if (c4059j1 != null && c4059j1.isActive() && (c4059j0 = this.f69843e) != null) {
            c4059j0.mo6132a(null);
        }
        this.f69843e = C4101g.m6221c(this.f69842d, null, null, new a(aVar, null), 3);
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<MediaEntity> cVar) {
    }
}
