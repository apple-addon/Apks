package p279N5;

import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3877d extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public static final C3877d f13189c = new C3877d(12, 13);

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28212F("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.mo28212F("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
