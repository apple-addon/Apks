package p421uc;

import android.content.Context;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.k;
import p263mc.O;
import p308oi.q;
import p322pc.c0;
import p322pc.d0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f76676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76679d;

    public s(Context context, ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f76676a = context;
        this.f76677b = arrayList;
        this.f76678c = interfaceC7000t0;
        this.f76679d = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        d0.a(this.f76676a.getString(R.string.appwidget_recently_played_title), interfaceC6988n2, 0);
        ArrayList arrayList = this.f76677b;
        if (arrayList != null) {
            c0.a(G.j(arrayList, ((Boolean) this.f76678c.getValue()).booleanValue(), ((O.d) this.f76679d.getValue()).f65286c), null, null, C6293a.f76581b, interfaceC6988n2, 24576);
        }
        return Unit.f62964a;
    }
}
