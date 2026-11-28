package p234L0;

import java.util.List;
import java.util.Map;
import p108F.C1184K;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: L0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3418k implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3419l f11461a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11462b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3425r f11463c;

    public C3418k(C3419l c3419l, Object obj, C3425r c3425r) {
        this.f11461a = c3419l;
        this.f11462b = obj;
        this.f11463c = c3425r;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C3419l c3419l = this.f11461a;
        C1184K<Object, InterfaceC3421n> c1184k = c3419l.f11466b;
        Object obj = this.f11462b;
        InterfaceC3421n interfaceC3421nM2044k = c1184k.m2044k(obj);
        C3425r c3425r = this.f11463c;
        if (interfaceC3421nM2044k == c3425r) {
            Map<String, List<Object>> mapMo5329c = c3425r.mo5329c();
            boolean zIsEmpty = mapMo5329c.isEmpty();
            Map<Object, Map<String, List<Object>>> map = c3419l.f11465a;
            if (zIsEmpty) {
                map.remove(obj);
            } else {
                map.put(obj, mapMo5329c);
            }
        }
    }
}
