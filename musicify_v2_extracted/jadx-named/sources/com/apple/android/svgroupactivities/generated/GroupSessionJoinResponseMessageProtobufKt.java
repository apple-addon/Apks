package com.apple.android.svgroupactivities.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinResponseMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GroupSessionJoinResponseMessageProtobufKt {
    public static final GroupSessionJoinResponseMessageProtobufKt INSTANCE = new GroupSessionJoinResponseMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinResponseMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinResponseMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinResponseMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinResponseMessageProtobuf;", "value", "", "participantIdentifier", "getParticipantIdentifier", "()Ljava/lang/String;", "setParticipantIdentifier", "(Ljava/lang/String;)V", "clearParticipantIdentifier", "", "hasParticipantIdentifier", "", "approved", "getApproved", "()Z", "setApproved", "(Z)V", "clearApproved", "hasApproved", "Companion", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MRGroupSessions.GroupSessionJoinResponseMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinResponseMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinResponseMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinResponseMessageProtobuf$Builder;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(MRGroupSessions.GroupSessionJoinResponseMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MRGroupSessions.GroupSessionJoinResponseMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ MRGroupSessions.GroupSessionJoinResponseMessageProtobuf _build() {
            MRGroupSessions.GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(groupSessionJoinResponseMessageProtobufBuild, "build(...)");
            return groupSessionJoinResponseMessageProtobufBuild;
        }

        public final void clearApproved() {
            this._builder.clearApproved();
        }

        public final void clearParticipantIdentifier() {
            this._builder.clearParticipantIdentifier();
        }

        public final boolean getApproved() {
            return this._builder.getApproved();
        }

        public final String getParticipantIdentifier() {
            String participantIdentifier = this._builder.getParticipantIdentifier();
            C19981l.m26524f(participantIdentifier, "getParticipantIdentifier(...)");
            return participantIdentifier;
        }

        public final boolean hasApproved() {
            return this._builder.hasApproved();
        }

        public final boolean hasParticipantIdentifier() {
            return this._builder.hasParticipantIdentifier();
        }

        public final void setApproved(boolean z10) {
            this._builder.setApproved(z10);
        }

        public final void setParticipantIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setParticipantIdentifier(value);
        }

        private Dsl(MRGroupSessions.GroupSessionJoinResponseMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private GroupSessionJoinResponseMessageProtobufKt() {
    }
}
