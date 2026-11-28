package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.room.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9481T extends C9491j.a {

    /* JADX INFO: renamed from: b */
    public final C9491j f34231b;

    /* JADX INFO: renamed from: c */
    public final WeakReference<C9491j.a> f34232c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9481T(C9491j c9491j, C9491j.a delegate) {
        super(delegate.f34276a);
        C19981l.m26525g(delegate, "delegate");
        this.f34231b = c9491j;
        this.f34232c = new WeakReference<>(delegate);
    }

    @Override // androidx.room.C9491j.a
    /* JADX INFO: renamed from: a */
    public final void mo13827a(Set<String> tables) {
        C19981l.m26525g(tables, "tables");
        C9491j.a aVar = this.f34232c.get();
        if (aVar == null) {
            this.f34231b.m13852b(this);
        } else {
            aVar.mo13827a(tables);
        }
    }
}
