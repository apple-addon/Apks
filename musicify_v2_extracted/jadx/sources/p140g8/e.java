package p140g8;

import D1.p;
import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.l;
import p020ai.t;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f58672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f58673b;

    public e(final a aVar, final Context context) {
        l.g(context, "context");
        this.f58672a = aVar.b(context);
        this.f58673b = p020ai.l.b(new a() { // from class: g8.d
            @Override // p308oi.a
            public final Object invoke() {
                e eVar = this.f58669a;
                return eVar.f58672a.getWeight() < p.f2519f.f2521a ? a.a(aVar, 0L, 0L, 30).b(context) : eVar.f58672a;
            }
        });
    }
}
