package na;

import androidx.room.AbstractC9487f;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: na.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20774d extends AbstractC9487f<C20771a> {
    @Override // androidx.room.AbstractC9487f
    public final void bind(InterfaceC21052c statement, C20771a c20771a) {
        C20771a entity = c20771a;
        C19981l.m26525g(statement, "statement");
        C19981l.m26525g(entity, "entity");
        statement.mo13840J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC9487f
    public final String createQuery() {
        return "INSERT OR IGNORE INTO `channel_checkpoints` (`environment`,`appId`,`channelId`,`checkpoint`) VALUES (?,?,?,?)";
    }
}
