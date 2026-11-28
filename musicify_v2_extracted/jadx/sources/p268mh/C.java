package p268mh;

import E5.b;
import V0.C2544j;
import V0.W;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f65476a = new b(5);

    public static final W a(b bVar) {
        l.g(bVar, "<this>");
        ArrayList arrayList = (ArrayList) bVar.f3194a;
        W w = (W) (!arrayList.isEmpty() ? arrayList.remove(0) : null);
        return w == null ? C2544j.a() : w;
    }
}
