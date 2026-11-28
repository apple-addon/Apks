package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K2.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.FileStorageConnection", m24904f = "FileStorage.kt", m24905l = {101}, m24906m = "readScope")
public final class C3100Q<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3102T f10057a;

    /* JADX INFO: renamed from: b */
    public C3096M f10058b;

    /* JADX INFO: renamed from: c */
    public boolean f10059c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10060d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3102T<Object> f10061e;

    /* JADX INFO: renamed from: f */
    public int f10062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3100Q(C3102T c3102t, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10061e = c3102t;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10060d = obj;
        this.f10062f |= Integer.MIN_VALUE;
        return this.f10061e.mo4905b(null, this);
    }
}
