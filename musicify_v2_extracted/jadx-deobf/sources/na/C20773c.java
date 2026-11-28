package na;

import androidx.room.AbstractC9487f;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: na.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20773c extends AbstractC9487f<C20778h> {
    @Override // androidx.room.AbstractC9487f
    public final void bind(InterfaceC21052c statement, C20778h c20778h) {
        C20778h entity = c20778h;
        C19981l.m26525g(statement, "statement");
        C19981l.m26525g(entity, "entity");
        statement.mo13840J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC9487f
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `channel_subscriptions` (`environment`,`appId`,`channelId`,`replayCount`) VALUES (?,?,?,?)";
    }
}
