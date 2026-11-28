package na;

import androidx.room.AbstractC2972f;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC2972f<h> {
    @Override // androidx.room.AbstractC2972f
    public final void bind(p295o5.c statement, h hVar) {
        h entity = hVar;
        l.g(statement, "statement");
        l.g(entity, "entity");
        statement.J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC2972f
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `channel_subscriptions` (`environment`,`appId`,`channelId`,`replayCount`) VALUES (?,?,?,?)";
    }
}
