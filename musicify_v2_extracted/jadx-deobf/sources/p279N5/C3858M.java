package p279N5;

import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p666h5.AbstractC18874a;
import p790o5.InterfaceC21050a;

/* JADX INFO: renamed from: N5.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3858M extends AbstractC18874a {
    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: a */
    public final void mo5945a(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''", connection);
    }
}
