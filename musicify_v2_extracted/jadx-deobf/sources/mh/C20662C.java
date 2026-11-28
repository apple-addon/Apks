package mh;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p093E5.C1000b;
import p438V0.C6998j;
import p438V0.InterfaceC6976W;

/* JADX INFO: renamed from: mh.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20662C {

    /* JADX INFO: renamed from: a */
    public static final C1000b f67132a = new C1000b(5);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6976W m27222a(C1000b c1000b) {
        C19981l.m26525g(c1000b, "<this>");
        ArrayList arrayList = (ArrayList) c1000b.f3199a;
        InterfaceC6976W interfaceC6976W = (InterfaceC6976W) (!arrayList.isEmpty() ? arrayList.remove(0) : null);
        return interfaceC6976W == null ? C6998j.m9441a() : interfaceC6976W;
    }
}
