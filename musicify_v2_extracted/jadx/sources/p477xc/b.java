package p477xc;

import com.apple.android.svgroupactivities.generated.MRGroupSessions;
import com.apple.android.svgroupactivities.generated.MRUserIdentity;
import kotlin.jvm.internal.l;
import p458wc.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static a a(MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf, int i10, boolean z10) {
        boolean z11;
        String identifier = groupSessionParticipantProtobuf.getIdentity().getIdentifier();
        l.f(identifier, "getIdentifier(...)");
        String identifier2 = groupSessionParticipantProtobuf.getIdentifier();
        l.f(identifier2, "getIdentifier(...)");
        boolean z12 = false;
        boolean z13 = groupSessionParticipantProtobuf.getIdentity().getType() == MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity;
        String displayName = groupSessionParticipantProtobuf.getIdentity().getDisplayName();
        l.f(displayName, "getDisplayName(...)");
        if ((i10 & 1) > 0) {
            z12 = true;
            z11 = true;
        } else {
            z11 = true;
        }
        return new a(identifier, identifier2, z13, displayName, z12, groupSessionParticipantProtobuf.getConnected(), (i10 & 2) > 0 ? z11 : false, groupSessionParticipantProtobuf.getGuest(), z10, 128);
    }
}
