package p653g5;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: g5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.driver.SupportSQLitePooledConnection", m24904f = "SupportSQLiteConnectionPool.android.kt", m24905l = {83}, m24906m = "transaction")
public final class C18673d<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18672c f60169a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21518b f60170b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f60171c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18672c f60172d;

    /* JADX INFO: renamed from: e */
    public int f60173e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18673d(C18672c c18672c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f60172d = c18672c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f60171c = obj;
        this.f60173e |= Integer.MIN_VALUE;
        return this.f60172d.m24794e(null, null, this);
    }
}
