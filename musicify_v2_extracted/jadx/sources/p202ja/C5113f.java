package p202ja;

import O2.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$clearAllPreferencesInternal$2", f = "AppStatePreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5113f extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f60806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f60807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f60810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f60811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f60812h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f60813j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5113f(long j10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, int i10, Continuation<? super C5113f> continuation) {
        super(2, continuation);
        this.f60806b = j10;
        this.f60807c = z10;
        this.f60808d = z11;
        this.f60809e = z12;
        this.f60810f = z13;
        this.f60811g = z14;
        this.f60812h = str;
        this.f60813j = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5113f c5113f = new C5113f(this.f60806b, this.f60807c, this.f60808d, this.f60809e, this.f60810f, this.f60811g, this.f60812h, this.f60813j, continuation);
        c5113f.f60805a = obj;
        return c5113f;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((C5113f) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60805a;
        aVar2.f();
        aVar2.f14414a.clear();
        aVar2.h(C5107c.f60745h, new Long(this.f60806b));
        aVar2.h(C5107c.f60715K, Boolean.valueOf(this.f60807c));
        aVar2.h(C5107c.f60761y, Boolean.valueOf(this.f60808d));
        aVar2.h(C5107c.f60716L, Boolean.valueOf(this.f60809e));
        C5107c.f60731a.getClass();
        aVar2.h(C5107c.f60714J, Boolean.valueOf(this.f60810f));
        aVar2.h(C5107c.f60757t, Boolean.valueOf(this.f60811g));
        aVar2.h(C5107c.f60748j, this.f60812h);
        Y.f60604a.getClass();
        aVar2.h(Y.f60594F, Integer.valueOf(this.f60813j));
        return Unit.f62964a;
    }
}
