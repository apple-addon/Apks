package p484X6;

import android.os.Bundle;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.Serializable;
import p292Nj.C4125s;
import p537Zj.C8348c;

/* JADX INFO: renamed from: X6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.account.AccountCoordinator", m24904f = "AccountCoordinator.kt", m24905l = {224, 87, 94, 99, 115, 115, 115}, m24906m = "signIn")
public final class C7677b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f26197a;

    /* JADX INFO: renamed from: b */
    public Serializable f26198b;

    /* JADX INFO: renamed from: c */
    public Bundle f26199c;

    /* JADX INFO: renamed from: d */
    public C4125s f26200d;

    /* JADX INFO: renamed from: e */
    public C8348c f26201e;

    /* JADX INFO: renamed from: f */
    public int f26202f;

    /* JADX INFO: renamed from: g */
    public boolean f26203g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f26204h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C7680e f26205j;

    /* JADX INFO: renamed from: k */
    public int f26206k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7677b(C7680e c7680e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26205j = c7680e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26204h = obj;
        this.f26206k |= Integer.MIN_VALUE;
        return this.f26205j.m10214b(null, null, this);
    }
}
