package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends C2976j.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2976j f33717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<C2976j.a> f33718c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(C2976j c2976j, C2976j.a delegate) {
        super(delegate.f33761a);
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f33717b = c2976j;
        this.f33718c = new WeakReference<>(delegate);
    }

    @Override // androidx.room.C2976j.a
    public final void a(Set<String> tables) {
        kotlin.jvm.internal.l.g(tables, "tables");
        C2976j.a aVar = this.f33718c.get();
        if (aVar == null) {
            this.f33717b.b(this);
        } else {
            aVar.a(tables);
        }
    }
}
