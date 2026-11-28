package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegateInfo extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder {
    public static final int ACCOUNTCAPABILITIES_FIELD_NUMBER = 10;
    public static final int ACCOUNTID_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.DelegateInfo DEFAULT_INSTANCE = null;
    public static final int DELEGATEINFOID_FIELD_NUMBER = 1;
    public static final int DEVICEGUID_FIELD_NUMBER = 4;
    public static final int DEVICENAME_FIELD_NUMBER = 5;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DelegateInfo> PARSER = null;
    public static final int PRIVATELISTENINGENABLED_FIELD_NUMBER = 9;
    public static final int REQUESTUSERAGENT_FIELD_NUMBER = 7;
    public static final int SYSTEMRELEASETYPE_FIELD_NUMBER = 6;
    public static final int TIMEZONENAME_FIELD_NUMBER = 8;
    public static final int UUID_FIELD_NUMBER = 3;
    private static final com.google.protobuf.K.h.a<java.lang.Integer, com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> accountCapabilities_converter_ = null;
    private static final long serialVersionUID = 0;
    private java.util.List<java.lang.Integer> accountCapabilities_;
    private long accountID_;
    private int bitField0_;
    private long delegateInfoID_;
    private volatile java.lang.Object deviceGUID_;
    private volatile java.lang.Object deviceName_;
    private byte memoizedIsInitialized;
    private boolean privateListeningEnabled_;
    private volatile java.lang.Object requestUserAgent_;
    private int systemReleaseType_;
    private volatile java.lang.Object timeZoneName_;
    private volatile java.lang.Object uuid_;



    /* JADX INFO: compiled from: MusicApp */
    public static final enum AccountCapabilities extends java.lang.Enum<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities CATALOG_PLAYBACK = null;
        public static final int CATALOG_PLAYBACK_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities DELEGATION = null;
        public static final int DELEGATION_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities NONE = null;
        public static final int NONE_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[] $values() {
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r2 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.DELEGATION
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities
                java.lang.String r1 = "CATALOG_PLAYBACK"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities
                java.lang.String r1 = "DELEGATION"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.DELEGATION = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = $values()
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.$VALUES = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities$1 r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = values()
                com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.VALUES = r0
                return
        }

        private AccountCapabilities(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities forNumber(int r1) {
                if (r1 == 0) goto L10
                r0 = 1
                if (r1 == r0) goto Ld
                r0 = 2
                if (r1 == r0) goto La
                r1 = 0
                return r1
            La:
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.DELEGATION
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[] values() {
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities[] r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.DelegateInfo.Builder> implements com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder {
        private java.util.List<java.lang.Integer> accountCapabilities_;
        private long accountID_;
        private int bitField0_;
        private long delegateInfoID_;
        private java.lang.Object deviceGUID_;
        private java.lang.Object deviceName_;
        private boolean privateListeningEnabled_;
        private java.lang.Object requestUserAgent_;
        private int systemReleaseType_;
        private java.lang.Object timeZoneName_;
        private java.lang.Object uuid_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.uuid_ = r0
                r2.deviceGUID_ = r0
                r2.deviceName_ = r0
                r1 = 0
                r2.systemReleaseType_ = r1
                r2.requestUserAgent_ = r0
                r2.timeZoneName_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.accountCapabilities_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                java.lang.String r2 = ""
                r1.uuid_ = r2
                r1.deviceGUID_ = r2
                r1.deviceName_ = r2
                r0 = 0
                r1.systemReleaseType_ = r0
                r1.requestUserAgent_ = r2
                r1.timeZoneName_ = r2
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r1.accountCapabilities_ = r2
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.DelegateInfo r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                long r1 = r4.delegateInfoID_
                com.apple.android.music.remoteclient.generated.DelegateInfo.k(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                long r2 = r4.accountID_
                com.apple.android.music.remoteclient.generated.DelegateInfo.i(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r4.uuid_
                com.apple.android.music.remoteclient.generated.DelegateInfo.r(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r4.deviceGUID_
                com.apple.android.music.remoteclient.generated.DelegateInfo.l(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r4.deviceName_
                com.apple.android.music.remoteclient.generated.DelegateInfo.m(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                int r2 = r4.systemReleaseType_
                com.apple.android.music.remoteclient.generated.DelegateInfo.p(r2, r5)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                java.lang.Object r2 = r4.requestUserAgent_
                com.apple.android.music.remoteclient.generated.DelegateInfo.o(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                java.lang.Object r2 = r4.timeZoneName_
                com.apple.android.music.remoteclient.generated.DelegateInfo.q(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L66
                boolean r4 = r4.privateListeningEnabled_
                com.apple.android.music.remoteclient.generated.DelegateInfo.n(r5, r4)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                int r4 = com.apple.android.music.remoteclient.generated.DelegateInfo.b(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.DelegateInfo.j(r4, r5)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.DelegateInfo r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L14
                java.util.List<java.lang.Integer> r0 = r1.accountCapabilities_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.accountCapabilities_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
            L14:
                java.util.List<java.lang.Integer> r1 = r1.accountCapabilities_
                com.apple.android.music.remoteclient.generated.DelegateInfo.h(r2, r1)
                return
        }

        private void ensureAccountCapabilitiesIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r1 = r2.accountCapabilities_
                r0.<init>(r1)
                r2.accountCapabilities_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder addAccountCapabilities(com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAccountCapabilitiesIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.accountCapabilities_
                int r2 = r2.getNumber()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder addAllAccountCapabilities(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> r3) {
                r2 = this;
                r2.ensureAccountCapabilitiesIsMutable()
                java.util.Iterator r3 = r3.iterator()
            L7:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r3.next()
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities) r0
                java.util.List<java.lang.Integer> r1 = r2.accountCapabilities_
                int r0 = r0.getNumber()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.add(r0)
                goto L7
            L21:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r1 = 0
                r3.delegateInfoID_ = r1
                r3.accountID_ = r1
                java.lang.String r1 = ""
                r3.uuid_ = r1
                r3.deviceGUID_ = r1
                r3.deviceName_ = r1
                r3.systemReleaseType_ = r0
                r3.requestUserAgent_ = r1
                r3.timeZoneName_ = r1
                r3.privateListeningEnabled_ = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.accountCapabilities_ = r1
                r3.bitField0_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearAccountCapabilities() {
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.accountCapabilities_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearAccountID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.accountID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearDelegateInfoID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.delegateInfoID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearDeviceGUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                java.lang.String r0 = r0.getDeviceGUID()
                r1.deviceGUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearDeviceName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                java.lang.String r0 = r0.getDeviceName()
                r1.deviceName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearPrivateListeningEnabled() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.privateListeningEnabled_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearRequestUserAgent() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                java.lang.String r0 = r0.getRequestUserAgent()
                r1.requestUserAgent_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearSystemReleaseType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.systemReleaseType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearTimeZoneName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                java.lang.String r0 = r0.getTimeZoneName()
                r1.timeZoneName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clearUuid() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                java.lang.String r0 = r0.getUuid()
                r1.uuid_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities getAccountCapabilities(int r2) {
                r1 = this;
                com.google.protobuf.K$h$a r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.s()
                java.util.List<java.lang.Integer> r1 = r1.accountCapabilities_
                java.lang.Object r1 = r1.get(r2)
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r1 = r0.convert(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public int getAccountCapabilitiesCount() {
                r0 = this;
                java.util.List<java.lang.Integer> r0 = r0.accountCapabilities_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> getAccountCapabilitiesList() {
                r2 = this;
                com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
                java.util.List<java.lang.Integer> r2 = r2.accountCapabilities_
                com.google.protobuf.K$h$a r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.s()
                r0.<init>(r2, r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getAccountID() {
                r2 = this;
                long r0 = r2.accountID_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfo getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getDelegateInfoID() {
                r2 = this;
                long r0 = r2.delegateInfoID_
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.lang.String getDeviceGUID() {
                r2 = this;
                java.lang.Object r0 = r2.deviceGUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.deviceGUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getDeviceGUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.deviceGUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.deviceGUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.lang.String getDeviceName() {
                r2 = this;
                java.lang.Object r0 = r2.deviceName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.deviceName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getDeviceNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.deviceName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.deviceName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean getPrivateListeningEnabled() {
                r0 = this;
                boolean r0 = r0.privateListeningEnabled_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.lang.String getRequestUserAgent() {
                r2 = this;
                java.lang.Object r0 = r2.requestUserAgent_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.requestUserAgent_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestUserAgentBytes() {
                r2 = this;
                java.lang.Object r0 = r2.requestUserAgent_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.requestUserAgent_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType getSystemReleaseType() {
                r0 = this;
                int r0 = r0.systemReleaseType_
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.UNKNOWN
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.lang.String getTimeZoneName() {
                r2 = this;
                java.lang.Object r0 = r2.timeZoneName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.timeZoneName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getTimeZoneNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.timeZoneName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.timeZoneName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public java.lang.String getUuid() {
                r2 = this;
                java.lang.Object r0 = r2.uuid_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.uuid_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getUuidBytes() {
                r2 = this;
                java.lang.Object r0 = r2.uuid_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.uuid_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasAccountID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDelegateInfoID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDeviceGUID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDeviceName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasPrivateListeningEnabled() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasRequestUserAgent() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasSystemReleaseType() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasTimeZoneName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasUuid() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo$Builder> r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder mergeFrom(com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasDelegateInfoID()
                if (r0 == 0) goto L14
                long r0 = r3.getDelegateInfoID()
                r2.setDelegateInfoID(r0)
            L14:
                boolean r0 = r3.hasAccountID()
                if (r0 == 0) goto L21
                long r0 = r3.getAccountID()
                r2.setAccountID(r0)
            L21:
                boolean r0 = r3.hasUuid()
                if (r0 == 0) goto L36
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.g(r3)
                r2.uuid_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L36:
                boolean r0 = r3.hasDeviceGUID()
                if (r0 == 0) goto L4b
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.c(r3)
                r2.deviceGUID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L4b:
                boolean r0 = r3.hasDeviceName()
                if (r0 == 0) goto L60
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.d(r3)
                r2.deviceName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
                r2.onChanged()
            L60:
                boolean r0 = r3.hasSystemReleaseType()
                if (r0 == 0) goto L6d
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = r3.getSystemReleaseType()
                r2.setSystemReleaseType(r0)
            L6d:
                boolean r0 = r3.hasRequestUserAgent()
                if (r0 == 0) goto L82
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.e(r3)
                r2.requestUserAgent_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 64
                r2.bitField0_ = r0
                r2.onChanged()
            L82:
                boolean r0 = r3.hasTimeZoneName()
                if (r0 == 0) goto L97
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.f(r3)
                r2.timeZoneName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            L97:
                boolean r0 = r3.hasPrivateListeningEnabled()
                if (r0 == 0) goto La4
                boolean r0 = r3.getPrivateListeningEnabled()
                r2.setPrivateListeningEnabled(r0)
            La4:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Ld2
                java.util.List<java.lang.Integer> r0 = r2.accountCapabilities_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lc3
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.a(r3)
                r2.accountCapabilities_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r2.bitField0_ = r0
                goto Lcf
            Lc3:
                r2.ensureAccountCapabilitiesIsMutable()
                java.util.List<java.lang.Integer> r0 = r2.accountCapabilities_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.a(r3)
                r0.addAll(r1)
            Lcf:
                r2.onChanged()
            Ld2:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.DelegateInfo
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r2
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lf6
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 10
                r3 = 1
                switch(r1) {
                    case 0: goto L16;
                    case 8: goto Le0;
                    case 16: goto Ld2;
                    case 26: goto Lc4;
                    case 34: goto Lb6;
                    case 42: goto La8;
                    case 48: goto L8e;
                    case 58: goto L80;
                    case 66: goto L73;
                    case 72: goto L66;
                    case 80: goto L4b;
                    case 82: goto L1e;
                    default: goto L10;
                }     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L10:
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r1 != 0) goto L4
            L16:
                r0 = r3
                goto L4
            L18:
                r6 = move-exception
                goto Lf2
            L1b:
                r6 = move-exception
                goto Led
            L1e:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L26:
                int r3 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r3 <= 0) goto L47
                int r3 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r4 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.forNumber(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r4 != 0) goto L3a
                r5.mergeUnknownVarintField(r2, r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L26
            L3a:
                r5.ensureAccountCapabilitiesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.util.List<java.lang.Integer> r4 = r5.accountCapabilities_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r4.add(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L26
            L47:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L4b:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r3 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r3 != 0) goto L59
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L59:
                r5.ensureAccountCapabilitiesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.util.List<java.lang.Integer> r2 = r5.accountCapabilities_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.add(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L66:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.privateListeningEnabled_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 256(0x100, float:3.59E-43)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L73:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.timeZoneName_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 128(0x80, float:1.8E-43)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L80:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.requestUserAgent_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 64
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L8e:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r2 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L9e
                r2 = 6
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L9e:
                r5.systemReleaseType_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 32
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            La8:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.deviceName_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Lb6:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.deviceGUID_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 8
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Lc4:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.uuid_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Ld2:
                long r1 = r6.H()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.accountID_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Le0:
                long r1 = r6.u()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.delegateInfoID_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Led:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L18
                throw r6     // Catch: java.lang.Throwable -> L18
            Lf2:
                r5.onChanged()
                throw r6
            Lf6:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.DelegateInfo.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setAccountCapabilities(int r2, com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities r3) {
                r1 = this;
                r3.getClass()
                r1.ensureAccountCapabilitiesIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.accountCapabilities_
                int r3 = r3.getNumber()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setAccountID(long r1) {
                r0 = this;
                r0.accountID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setDelegateInfoID(long r1) {
                r0 = this;
                r0.delegateInfoID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setDeviceGUID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.deviceGUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setDeviceGUIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.deviceGUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setDeviceName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.deviceName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setDeviceNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.deviceName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setPrivateListeningEnabled(boolean r1) {
                r0 = this;
                r0.privateListeningEnabled_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setRequestUserAgent(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.requestUserAgent_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setRequestUserAgentBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.requestUserAgent_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setSystemReleaseType(com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.systemReleaseType_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setTimeZoneName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.timeZoneName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setTimeZoneNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.timeZoneName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setUuid(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.uuid_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder setUuidBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.uuid_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SystemReleaseType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType CARRIER = null;
        public static final int CARRIER_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType CUSTOMER = null;
        public static final int CUSTOMER_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType DEVELOPER = null;
        public static final int DEVELOPER_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType INTERNAL = null;
        public static final int INTERNAL_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType UNKNOWN = null;
        public static final int UNKNOWN_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[] $values() {
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.UNKNOWN
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CUSTOMER
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r2 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CARRIER
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r3 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.DEVELOPER
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r4 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.INTERNAL
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.UNKNOWN = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType
                java.lang.String r1 = "CUSTOMER"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CUSTOMER = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType
                java.lang.String r1 = "CARRIER"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CARRIER = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType
                java.lang.String r1 = "DEVELOPER"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.DEVELOPER = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType
                java.lang.String r1 = "INTERNAL"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.INTERNAL = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType$1 r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = values()
                com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.VALUES = r0
                return
        }

        private SystemReleaseType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType forNumber(int r1) {
                if (r1 == 0) goto L1c
                r0 = 1
                if (r1 == r0) goto L19
                r0 = 2
                if (r1 == r0) goto L16
                r0 = 3
                if (r1 == r0) goto L13
                r0 = 4
                if (r1 == r0) goto L10
                r1 = 0
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.INTERNAL
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.DEVELOPER
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CARRIER
                return r1
            L19:
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.CUSTOMER
                return r1
            L1c:
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.UNKNOWN
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[] values() {
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType[] r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.DelegateInfo$1 r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.DelegateInfo.accountCapabilities_converter_ = r0
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo
            r0.<init>()
            com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.DelegateInfo$2 r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$2
            r0.<init>()
            com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER = r0
            return
    }

    private DelegateInfo() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.delegateInfoID_ = r0
            r3.accountID_ = r0
            java.lang.String r0 = ""
            r3.uuid_ = r0
            r3.deviceGUID_ = r0
            r3.deviceName_ = r0
            r1 = 0
            r3.systemReleaseType_ = r1
            r3.requestUserAgent_ = r0
            r3.timeZoneName_ = r0
            r3.privateListeningEnabled_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.uuid_ = r0
            r3.deviceGUID_ = r0
            r3.deviceName_ = r0
            r3.systemReleaseType_ = r1
            r3.requestUserAgent_ = r0
            r3.timeZoneName_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.accountCapabilities_ = r0
            return
    }

    public /* synthetic */ DelegateInfo(com.apple.android.music.remoteclient.generated.DelegateInfo.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private DelegateInfo(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            r0 = 0
            r2.delegateInfoID_ = r0
            r2.accountID_ = r0
            java.lang.String r3 = ""
            r2.uuid_ = r3
            r2.deviceGUID_ = r3
            r2.deviceName_ = r3
            r0 = 0
            r2.systemReleaseType_ = r0
            r2.requestUserAgent_ = r3
            r2.timeZoneName_ = r3
            r2.privateListeningEnabled_ = r0
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.util.List<java.lang.Integer> r0 = r0.accountCapabilities_
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.lang.Object r0 = r0.deviceGUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.lang.Object r0 = r0.deviceName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.lang.Object r0 = r0.requestUserAgent_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.lang.Object r0 = r0.timeZoneName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object g(com.apple.android.music.remoteclient.generated.DelegateInfo r0) {
            java.lang.Object r0 = r0.uuid_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.util.List r1) {
            r0.accountCapabilities_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.DelegateInfo r0, long r1) {
            r0.accountID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(int r0, com.apple.android.music.remoteclient.generated.DelegateInfo r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.DelegateInfo r0, long r1) {
            r0.delegateInfoID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.lang.Object r1) {
            r0.deviceGUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.lang.Object r1) {
            r0.deviceName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.DelegateInfo r0, boolean r1) {
            r0.privateListeningEnabled_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo.Builder newBuilder(com.apple.android.music.remoteclient.generated.DelegateInfo r1) {
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.lang.Object r1) {
            r0.requestUserAgent_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(int r0, com.apple.android.music.remoteclient.generated.DelegateInfo r1) {
            r1.systemReleaseType_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DelegateInfo parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DelegateInfo> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.lang.Object r1) {
            r0.timeZoneName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void r(com.apple.android.music.remoteclient.generated.DelegateInfo r0, java.lang.Object r1) {
            r0.uuid_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.h.a s() {
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.accountCapabilities_converter_
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.DelegateInfo
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.DelegateInfo r7 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r7
            boolean r1 = r6.hasDelegateInfoID()
            boolean r2 = r7.hasDelegateInfoID()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasDelegateInfoID()
            if (r1 == 0) goto L2e
            long r1 = r6.getDelegateInfoID()
            long r4 = r7.getDelegateInfoID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L2e
            return r3
        L2e:
            boolean r1 = r6.hasAccountID()
            boolean r2 = r7.hasAccountID()
            if (r1 == r2) goto L39
            return r3
        L39:
            boolean r1 = r6.hasAccountID()
            if (r1 == 0) goto L4c
            long r1 = r6.getAccountID()
            long r4 = r7.getAccountID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L4c
            return r3
        L4c:
            boolean r1 = r6.hasUuid()
            boolean r2 = r7.hasUuid()
            if (r1 == r2) goto L57
            return r3
        L57:
            boolean r1 = r6.hasUuid()
            if (r1 == 0) goto L6c
            java.lang.String r1 = r6.getUuid()
            java.lang.String r2 = r7.getUuid()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6c
            return r3
        L6c:
            boolean r1 = r6.hasDeviceGUID()
            boolean r2 = r7.hasDeviceGUID()
            if (r1 == r2) goto L77
            return r3
        L77:
            boolean r1 = r6.hasDeviceGUID()
            if (r1 == 0) goto L8c
            java.lang.String r1 = r6.getDeviceGUID()
            java.lang.String r2 = r7.getDeviceGUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8c
            return r3
        L8c:
            boolean r1 = r6.hasDeviceName()
            boolean r2 = r7.hasDeviceName()
            if (r1 == r2) goto L97
            return r3
        L97:
            boolean r1 = r6.hasDeviceName()
            if (r1 == 0) goto Lac
            java.lang.String r1 = r6.getDeviceName()
            java.lang.String r2 = r7.getDeviceName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lac
            return r3
        Lac:
            boolean r1 = r6.hasSystemReleaseType()
            boolean r2 = r7.hasSystemReleaseType()
            if (r1 == r2) goto Lb7
            return r3
        Lb7:
            boolean r1 = r6.hasSystemReleaseType()
            if (r1 == 0) goto Lc4
            int r1 = r6.systemReleaseType_
            int r2 = r7.systemReleaseType_
            if (r1 == r2) goto Lc4
            return r3
        Lc4:
            boolean r1 = r6.hasRequestUserAgent()
            boolean r2 = r7.hasRequestUserAgent()
            if (r1 == r2) goto Lcf
            return r3
        Lcf:
            boolean r1 = r6.hasRequestUserAgent()
            if (r1 == 0) goto Le4
            java.lang.String r1 = r6.getRequestUserAgent()
            java.lang.String r2 = r7.getRequestUserAgent()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le4
            return r3
        Le4:
            boolean r1 = r6.hasTimeZoneName()
            boolean r2 = r7.hasTimeZoneName()
            if (r1 == r2) goto Lef
            return r3
        Lef:
            boolean r1 = r6.hasTimeZoneName()
            if (r1 == 0) goto L104
            java.lang.String r1 = r6.getTimeZoneName()
            java.lang.String r2 = r7.getTimeZoneName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L104
            return r3
        L104:
            boolean r1 = r6.hasPrivateListeningEnabled()
            boolean r2 = r7.hasPrivateListeningEnabled()
            if (r1 == r2) goto L10f
            return r3
        L10f:
            boolean r1 = r6.hasPrivateListeningEnabled()
            if (r1 == 0) goto L120
            boolean r1 = r6.getPrivateListeningEnabled()
            boolean r2 = r7.getPrivateListeningEnabled()
            if (r1 == r2) goto L120
            return r3
        L120:
            java.util.List<java.lang.Integer> r1 = r6.accountCapabilities_
            java.util.List<java.lang.Integer> r2 = r7.accountCapabilities_
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L12b
            return r3
        L12b:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L13a
            return r3
        L13a:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities getAccountCapabilities(int r2) {
            r1 = this;
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.accountCapabilities_converter_
            java.util.List<java.lang.Integer> r1 = r1.accountCapabilities_
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r0.convert(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities) r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public int getAccountCapabilitiesCount() {
            r0 = this;
            java.util.List<java.lang.Integer> r0 = r0.accountCapabilities_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> getAccountCapabilitiesList() {
            r2 = this;
            com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
            java.util.List<java.lang.Integer> r2 = r2.accountCapabilities_
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities> r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.accountCapabilities_converter_
            r0.<init>(r2, r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public long getAccountID() {
            r2 = this;
            long r0 = r2.accountID_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfo getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public long getDelegateInfoID() {
            r2 = this;
            long r0 = r2.delegateInfoID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.lang.String getDeviceGUID() {
            r2 = this;
            java.lang.Object r0 = r2.deviceGUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.deviceGUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getDeviceGUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.deviceGUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.deviceGUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.lang.String getDeviceName() {
            r2 = this;
            java.lang.Object r0 = r2.deviceName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.deviceName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getDeviceNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.deviceName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.deviceName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DelegateInfo> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean getPrivateListeningEnabled() {
            r0 = this;
            boolean r0 = r0.privateListeningEnabled_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.lang.String getRequestUserAgent() {
            r2 = this;
            java.lang.Object r0 = r2.requestUserAgent_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.requestUserAgent_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestUserAgentBytes() {
            r2 = this;
            java.lang.Object r0 = r2.requestUserAgent_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.requestUserAgent_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r6 = this;
            int r0 = r6.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r6.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            long r3 = r6.delegateInfoID_
            int r0 = com.google.protobuf.AbstractC4896k.m(r1, r3)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r6.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            long r4 = r6.accountID_
            int r1 = com.google.protobuf.AbstractC4896k.t(r3, r4)
            int r0 = r0 + r1
        L22:
            int r1 = r6.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L30
            r1 = 3
            java.lang.Object r4 = r6.uuid_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L30:
            int r1 = r6.bitField0_
            r4 = 8
            r1 = r1 & r4
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r6.deviceGUID_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L3e:
            int r1 = r6.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4c
            r1 = 5
            java.lang.Object r3 = r6.deviceName_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L4c:
            int r1 = r6.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5a
            r1 = 6
            int r3 = r6.systemReleaseType_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r3)
            int r0 = r0 + r1
        L5a:
            int r1 = r6.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L68
            r1 = 7
            java.lang.Object r3 = r6.requestUserAgent_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L68:
            int r1 = r6.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L75
            java.lang.Object r1 = r6.timeZoneName_
            int r1 = com.google.protobuf.I.computeStringSize(r4, r1)
            int r0 = r0 + r1
        L75:
            int r1 = r6.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L82
            r1 = 9
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L82:
            r1 = r2
        L83:
            java.util.List<java.lang.Integer> r3 = r6.accountCapabilities_
            int r3 = r3.size()
            if (r2 >= r3) goto L9f
            java.util.List<java.lang.Integer> r3 = r6.accountCapabilities_
            java.lang.Object r3 = r3.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.protobuf.AbstractC4896k.l(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L83
        L9f:
            int r0 = r0 + r1
            java.util.List<java.lang.Integer> r1 = r6.accountCapabilities_
            int r1 = r1.size()
            int r1 = r1 + r0
            com.google.protobuf.M0 r0 = r6.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r6.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType getSystemReleaseType() {
            r0 = this;
            int r0 = r0.systemReleaseType_
            com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.DelegateInfo$SystemReleaseType r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.UNKNOWN
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.lang.String getTimeZoneName() {
            r2 = this;
            java.lang.Object r0 = r2.timeZoneName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.timeZoneName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getTimeZoneNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.timeZoneName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.timeZoneName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public java.lang.String getUuid() {
            r2 = this;
            java.lang.Object r0 = r2.uuid_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.uuid_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getUuidBytes() {
            r2 = this;
            java.lang.Object r0 = r2.uuid_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.uuid_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasAccountID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDelegateInfoID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDeviceGUID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDeviceName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasPrivateListeningEnabled() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasRequestUserAgent() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasSystemReleaseType() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasTimeZoneName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasUuid() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasDelegateInfoID()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getDelegateInfoID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L27:
            boolean r1 = r5.hasAccountID()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getAccountID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L3d:
            boolean r1 = r5.hasUuid()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getUuid()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r5.hasDeviceGUID()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getDeviceGUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            boolean r1 = r5.hasDeviceName()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getDeviceName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7f:
            boolean r1 = r5.hasSystemReleaseType()
            if (r1 == 0) goto L8f
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.systemReleaseType_
            int r0 = r0 + r1
        L8f:
            boolean r1 = r5.hasRequestUserAgent()
            if (r1 == 0) goto La5
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRequestUserAgent()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        La5:
            boolean r1 = r5.hasTimeZoneName()
            if (r1 == 0) goto Lbc
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getTimeZoneName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lbc:
            boolean r1 = r5.hasPrivateListeningEnabled()
            if (r1 == 0) goto Ld3
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getPrivateListeningEnabled()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Ld3:
            int r1 = r5.getAccountCapabilitiesCount()
            if (r1 <= 0) goto Le8
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List<java.lang.Integer> r1 = r5.accountCapabilities_
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Le8:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r5.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.DelegateInfo$Builder> r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = new com.apple.android.music.remoteclient.generated.DelegateInfo$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r2 = new com.apple.android.music.remoteclient.generated.DelegateInfo$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = new com.apple.android.music.remoteclient.generated.DelegateInfo$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            long r2 = r4.delegateInfoID_
            r5.T(r1, r2)
        Lb:
            int r0 = r4.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            long r2 = r4.accountID_
            r5.T(r1, r2)
        L16:
            int r0 = r4.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r4.uuid_
            com.google.protobuf.I.writeString(r5, r0, r2)
        L22:
            int r0 = r4.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.deviceGUID_
            com.google.protobuf.I.writeString(r5, r1, r0)
        L2e:
            int r0 = r4.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3a
            r0 = 5
            java.lang.Object r1 = r4.deviceName_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L3a:
            int r0 = r4.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L46
            int r0 = r4.systemReleaseType_
            r1 = 6
            r5.H(r1, r0)
        L46:
            int r0 = r4.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L52
            r0 = 7
            java.lang.Object r1 = r4.requestUserAgent_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L52:
            int r0 = r4.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r4.timeZoneName_
            com.google.protobuf.I.writeString(r5, r2, r0)
        L5d:
            int r0 = r4.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6a
            r0 = 9
            boolean r1 = r4.privateListeningEnabled_
            r5.x(r0, r1)
        L6a:
            r0 = 0
        L6b:
            java.util.List<java.lang.Integer> r1 = r4.accountCapabilities_
            int r1 = r1.size()
            if (r0 >= r1) goto L87
            java.util.List<java.lang.Integer> r1 = r4.accountCapabilities_
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = 10
            r5.H(r2, r1)
            int r0 = r0 + 1
            goto L6b
        L87:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
