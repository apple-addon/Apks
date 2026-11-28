package p953xc;

import com.apple.android.svgroupactivities.generated.MRGroupSessions;
import com.apple.android.svgroupactivities.generated.MRUserIdentity;
import kotlin.jvm.internal.C19981l;
import p932wc.C24676a;

/* JADX INFO: renamed from: xc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25091b {
    /* JADX INFO: renamed from: a */
    public static C24676a m31185a(MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf, int i10, boolean z10) {
        boolean z11;
        String identifier = groupSessionParticipantProtobuf.getIdentity().getIdentifier();
        C19981l.m26524f(identifier, "getIdentifier(...)");
        String identifier2 = groupSessionParticipantProtobuf.getIdentifier();
        C19981l.m26524f(identifier2, "getIdentifier(...)");
        boolean z12 = false;
        boolean z13 = groupSessionParticipantProtobuf.getIdentity().getType() == MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity;
        String displayName = groupSessionParticipantProtobuf.getIdentity().getDisplayName();
        C19981l.m26524f(displayName, "getDisplayName(...)");
        if ((i10 & 1) > 0) {
            z12 = true;
            z11 = true;
        } else {
            z11 = true;
        }
        return new C24676a(identifier, identifier2, z13, displayName, z12, groupSessionParticipantProtobuf.getConnected(), (i10 & 2) > 0 ? z11 : false, groupSessionParticipantProtobuf.getGuest(), z10, 128);
    }
}
