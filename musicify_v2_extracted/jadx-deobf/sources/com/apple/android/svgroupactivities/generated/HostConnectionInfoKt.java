package com.apple.android.svgroupactivities.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.protobuf.AbstractC17989h;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt;", "", "<init>", "()V", "Dsl", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HostConnectionInfoKt {
    public static final HostConnectionInfoKt INSTANCE = new HostConnectionInfoKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;", "", "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;", "_builder", "<init>", "(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V", "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;", "_build", "()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;", "", "clearPublicKey", "()V", "clearHandle", "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;", "Lcom/google/protobuf/h;", "value", "getPublicKey", "()Lcom/google/protobuf/h;", "setPublicKey", "(Lcom/google/protobuf/h;)V", "publicKey", "", "getHandle", "()Ljava/lang/String;", "setHandle", "(Ljava/lang/String;)V", PersonalSocialProfile.Attribute.HANDLE, "Companion", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InvitationDataOuterClass.HostConnectionInfo.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;", "builder", "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(InvitationDataOuterClass.HostConnectionInfo.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(InvitationDataOuterClass.HostConnectionInfo.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ InvitationDataOuterClass.HostConnectionInfo _build() {
            InvitationDataOuterClass.HostConnectionInfo hostConnectionInfoBuild = this._builder.build();
            C19981l.m26524f(hostConnectionInfoBuild, "build(...)");
            return hostConnectionInfoBuild;
        }

        public final void clearHandle() {
            this._builder.clearHandle();
        }

        public final void clearPublicKey() {
            this._builder.clearPublicKey();
        }

        public final String getHandle() {
            String handle = this._builder.getHandle();
            C19981l.m26524f(handle, "getHandle(...)");
            return handle;
        }

        public final AbstractC17989h getPublicKey() {
            AbstractC17989h publicKey = this._builder.getPublicKey();
            C19981l.m26524f(publicKey, "getPublicKey(...)");
            return publicKey;
        }

        public final void setHandle(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setHandle(value);
        }

        public final void setPublicKey(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setPublicKey(value);
        }

        private Dsl(InvitationDataOuterClass.HostConnectionInfo.Builder builder) {
            this._builder = builder;
        }
    }

    private HostConnectionInfoKt() {
    }
}
