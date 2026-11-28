package p952xb;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: xb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25089i {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC25084d m31183a(ArrayList arrayList, InterfaceC25084d.c type) {
        Object next;
        C19981l.m26525g(type, "type");
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((InterfaceC25084d) next).type() != type);
        if (next instanceof InterfaceC25084d) {
            return (InterfaceC25084d) next;
        }
        return null;
    }
}
