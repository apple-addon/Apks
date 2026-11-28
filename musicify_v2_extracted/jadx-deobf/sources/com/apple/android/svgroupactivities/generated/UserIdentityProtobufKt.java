package com.apple.android.svgroupactivities.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt;", "", "<init>", "()V", "Dsl", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UserIdentityProtobufKt {
    public static final UserIdentityProtobufKt INSTANCE = new UserIdentityProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;", "<init>", "(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;)V", "_build", "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;", "value", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", "clearIdentifier", "", "hasIdentifier", "", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "getDisplayName", "setDisplayName", "clearDisplayName", "hasDisplayName", "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;", "type", "getType", "()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;", "setType", "(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;)V", "clearType", "hasType", "Companion", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MRUserIdentity.UserIdentityProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;", "builder", "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MRUserIdentity.UserIdentityProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ MRUserIdentity.UserIdentityProtobuf _build() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobufBuild = this._builder.build();
            C19981l.m26524f(userIdentityProtobufBuild, "build(...)");
            return userIdentityProtobufBuild;
        }

        public final void clearDisplayName() {
            this._builder.clearDisplayName();
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final String getDisplayName() {
            String displayName = this._builder.getDisplayName();
            C19981l.m26524f(displayName, "getDisplayName(...)");
            return displayName;
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final MRUserIdentity.UserIdentityProtobuf.UserIdentityType getType() {
            MRUserIdentity.UserIdentityProtobuf.UserIdentityType type = this._builder.getType();
            C19981l.m26524f(type, "getType(...)");
            return type;
        }

        public final boolean hasDisplayName() {
            return this._builder.hasDisplayName();
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final void setDisplayName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisplayName(value);
        }

        public final void setIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setType(MRUserIdentity.UserIdentityProtobuf.UserIdentityType value) {
            C19981l.m26525g(value, "value");
            this._builder.setType(value);
        }

        private Dsl(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private UserIdentityProtobufKt() {
    }
}
