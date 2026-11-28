package p656g8;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.C19981l;
import p067D1.C0761p;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: g8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18692e {

    /* JADX INFO: renamed from: a */
    public final Typeface f60227a;

    /* JADX INFO: renamed from: b */
    public final C8543t f60228b;

    public C18692e(final C18688a c18688a, final Context context) {
        C19981l.m26525g(context, "context");
        this.f60227a = c18688a.m24821b(context);
        this.f60228b = C8535l.m11031b(new InterfaceC21222a() { // from class: g8.d
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                C18692e c18692e = this.f60224a;
                return c18692e.f60227a.getWeight() < C0761p.f2518f.f2520a ? C18688a.m24820a(c18688a, 0L, 0L, 30).m24821b(context) : c18692e.f60227a;
            }
        });
    }
}
