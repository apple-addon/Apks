package p279N5;

import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3887i extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public static final C3887i f13212c = new C3887i(4, 5);

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28212F("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        db2.mo28212F("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
