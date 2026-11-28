package p905v0;

import ee.C18287h;
import java.util.LinkedHashMap;
import p786o1.C21024s;

/* JADX INFO: renamed from: v0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23611a extends AbstractC23618h implements InterfaceC23615e {

    /* JADX INFO: renamed from: a0 */
    public C23614d f78853a0;

    /* JADX INFO: renamed from: b0 */
    public C23616f f78854b0;

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        C23614d c23614d = this.f78853a0;
        if (c23614d != null) {
            mo29965n1();
            C18287h c18287h = c23614d.f78863d;
            C23616f c23616f = (C23616f) ((LinkedHashMap) c18287h.f58773a).get(this);
            if (c23616f != null) {
                c23616f.m29968c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c18287h.f58773a;
                C23616f c23616f2 = (C23616f) linkedHashMap.get(this);
                if (c23616f2 != null) {
                }
                linkedHashMap.remove(this);
                c23614d.f78862c.add(c23616f);
            }
        }
    }

    @Override // p905v0.InterfaceC23615e
    /* JADX INFO: renamed from: n1 */
    public final void mo29965n1() {
        this.f78854b0 = null;
        C21024s.m27795a(this);
    }
}
