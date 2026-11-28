package p577c6;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p721jk.C19583d;

/* JADX INFO: renamed from: c6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.fetch.HttpUriFetcher", m24904f = "HttpUriFetcher.kt", m24905l = {224}, m24906m = "executeNetworkRequest")
public final class C10145k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f37162a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10144j f37163b;

    /* JADX INFO: renamed from: c */
    public int f37164c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10145k(C10144j c10144j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f37163b = c10144j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f37162a = obj;
        this.f37164c |= Integer.MIN_VALUE;
        C19583d c19583d = C10144j.f37146f;
        return this.f37163b.m14675b(null, this);
    }
}
