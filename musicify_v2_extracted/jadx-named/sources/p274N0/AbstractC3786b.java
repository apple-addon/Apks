package p274N0;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p984z0.C25565a;
import p984z0.C25566a0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3786b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f12798a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final boolean m5770a(int i10, C25566a0 c25566a0, Object obj) {
        ArrayList<Object> arrayList = c25566a0.f87905a;
        if (arrayList == null) {
            m5771b(i10, c25566a0, null);
            return true;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = arrayList.get(i11);
            if (obj2 instanceof C25565a) {
                if (C19981l.m26521c(obj2, obj)) {
                    m5771b(0, c25566a0, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof C25566a0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (m5770a(i10, (C25566a0) obj2, obj)) {
                    m5771b(0, c25566a0, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m5771b(int i10, C25566a0 c25566a0, Object obj) {
        this.f12798a.add(new C3788d(i10, null, null));
    }

    /* JADX INFO: renamed from: c */
    public final void m5772c(int i10, Object obj, C25566a0 c25566a0, Object obj2) {
        if (c25566a0 != null || C19981l.m26521c(obj, InterfaceC25604n.a.f87992a)) {
            if (obj2 == null || c25566a0 == null) {
                m5771b(i10, c25566a0, null);
            } else {
                if (m5770a(i10, c25566a0, obj2)) {
                    return;
                }
                m5771b(i10, c25566a0, obj2);
            }
        }
    }
}
