package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegateInfo extends I implements DelegateInfoOrBuilder {
    public static final int ACCOUNTCAPABILITIES_FIELD_NUMBER = 10;
    public static final int ACCOUNTID_FIELD_NUMBER = 2;
    public static final int DELEGATEINFOID_FIELD_NUMBER = 1;
    public static final int DEVICEGUID_FIELD_NUMBER = 4;
    public static final int DEVICENAME_FIELD_NUMBER = 5;
    public static final int PRIVATELISTENINGENABLED_FIELD_NUMBER = 9;
    public static final int REQUESTUSERAGENT_FIELD_NUMBER = 7;
    public static final int SYSTEMRELEASETYPE_FIELD_NUMBER = 6;
    public static final int TIMEZONENAME_FIELD_NUMBER = 8;
    public static final int UUID_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private List<Integer> accountCapabilities_;
    private long accountID_;
    private int bitField0_;
    private long delegateInfoID_;
    private volatile Object deviceGUID_;
    private volatile Object deviceName_;
    private byte memoizedIsInitialized;
    private boolean privateListeningEnabled_;
    private volatile Object requestUserAgent_;
    private int systemReleaseType_;
    private volatile Object timeZoneName_;
    private volatile Object uuid_;
    private static final K.h.a<Integer, AccountCapabilities> accountCapabilities_converter_ = new K.h.a<Integer, AccountCapabilities>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.1
        @Override // com.google.protobuf.K.h.a
        public AccountCapabilities convert(Integer num) {
            AccountCapabilities accountCapabilitiesForNumber = AccountCapabilities.forNumber(num.intValue());
            return accountCapabilitiesForNumber == null ? AccountCapabilities.NONE : accountCapabilitiesForNumber;
        }
    };
    private static final DelegateInfo DEFAULT_INSTANCE = new DelegateInfo();

    @Deprecated
    public static final InterfaceC4912s0<DelegateInfo> PARSER = new AbstractC4880c<DelegateInfo>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.2
        @Override // com.google.protobuf.InterfaceC4912s0
        public DelegateInfo parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = DelegateInfo.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public enum AccountCapabilities implements K.c {
        NONE(0),
        CATALOG_PLAYBACK(1),
        DELEGATION(2);

        public static final int CATALOG_PLAYBACK_VALUE = 1;
        public static final int DELEGATION_VALUE = 2;
        public static final int NONE_VALUE = 0;
        private final int value;
        private static final K.d<AccountCapabilities> internalValueMap = new K.d<AccountCapabilities>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AccountCapabilities m60findValueByNumber(int i10) {
                return AccountCapabilities.forNumber(i10);
            }
        };
        private static final AccountCapabilities[] VALUES = values();

        AccountCapabilities(int i10) {
            this.value = i10;
        }

        public static AccountCapabilities forNumber(int i10) {
            if (i10 == 0) {
                return NONE;
            }
            if (i10 == 1) {
                return CATALOG_PLAYBACK;
            }
            if (i10 != 2) {
                return null;
            }
            return DELEGATION;
        }

        public static final C4908q.e getDescriptor() {
            return DelegateInfo.getDescriptor().r().get(1);
        }

        public static K.d<AccountCapabilities> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static AccountCapabilities valueOf(int i10) {
            return forNumber(i10);
        }

        public static AccountCapabilities valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements DelegateInfoOrBuilder {
        private List<Integer> accountCapabilities_;
        private long accountID_;
        private int bitField0_;
        private long delegateInfoID_;
        private Object deviceGUID_;
        private Object deviceName_;
        private boolean privateListeningEnabled_;
        private Object requestUserAgent_;
        private int systemReleaseType_;
        private Object timeZoneName_;
        private Object uuid_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(DelegateInfo delegateInfo) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                delegateInfo.delegateInfoID_ = this.delegateInfoID_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                delegateInfo.accountID_ = this.accountID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                delegateInfo.uuid_ = this.uuid_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                delegateInfo.deviceGUID_ = this.deviceGUID_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                delegateInfo.deviceName_ = this.deviceName_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                delegateInfo.systemReleaseType_ = this.systemReleaseType_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                delegateInfo.requestUserAgent_ = this.requestUserAgent_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                delegateInfo.timeZoneName_ = this.timeZoneName_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                delegateInfo.privateListeningEnabled_ = this.privateListeningEnabled_;
                i10 |= 256;
            }
            delegateInfo.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(DelegateInfo delegateInfo) {
            if ((this.bitField0_ & 512) != 0) {
                this.accountCapabilities_ = Collections.unmodifiableList(this.accountCapabilities_);
                this.bitField0_ &= -513;
            }
            delegateInfo.accountCapabilities_ = this.accountCapabilities_;
        }

        private void ensureAccountCapabilitiesIsMutable() {
            if ((this.bitField0_ & 512) == 0) {
                this.accountCapabilities_ = new ArrayList(this.accountCapabilities_);
                this.bitField0_ |= 512;
            }
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor;
        }

        public Builder addAccountCapabilities(AccountCapabilities accountCapabilities) {
            accountCapabilities.getClass();
            ensureAccountCapabilitiesIsMutable();
            this.accountCapabilities_.add(Integer.valueOf(accountCapabilities.getNumber()));
            onChanged();
            return this;
        }

        public Builder addAllAccountCapabilities(Iterable<? extends AccountCapabilities> iterable) {
            ensureAccountCapabilitiesIsMutable();
            Iterator<? extends AccountCapabilities> it = iterable.iterator();
            while (it.hasNext()) {
                this.accountCapabilities_.add(Integer.valueOf(it.next().getNumber()));
            }
            onChanged();
            return this;
        }

        public Builder clearAccountCapabilities() {
            this.accountCapabilities_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearAccountID() {
            this.bitField0_ &= -3;
            this.accountID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearDelegateInfoID() {
            this.bitField0_ &= -2;
            this.delegateInfoID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearDeviceGUID() {
            this.deviceGUID_ = DelegateInfo.getDefaultInstance().getDeviceGUID();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearDeviceName() {
            this.deviceName_ = DelegateInfo.getDefaultInstance().getDeviceName();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearPrivateListeningEnabled() {
            this.bitField0_ &= -257;
            this.privateListeningEnabled_ = false;
            onChanged();
            return this;
        }

        public Builder clearRequestUserAgent() {
            this.requestUserAgent_ = DelegateInfo.getDefaultInstance().getRequestUserAgent();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearSystemReleaseType() {
            this.bitField0_ &= -33;
            this.systemReleaseType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTimeZoneName() {
            this.timeZoneName_ = DelegateInfo.getDefaultInstance().getTimeZoneName();
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearUuid() {
            this.uuid_ = DelegateInfo.getDefaultInstance().getUuid();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AccountCapabilities getAccountCapabilities(int i10) {
            return (AccountCapabilities) DelegateInfo.accountCapabilities_converter_.convert(this.accountCapabilities_.get(i10));
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public int getAccountCapabilitiesCount() {
            return this.accountCapabilities_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public List<AccountCapabilities> getAccountCapabilitiesList() {
            return new K.h(this.accountCapabilities_, DelegateInfo.accountCapabilities_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getAccountID() {
            return this.accountID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getDeviceGUID() {
            Object obj = this.deviceGUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.deviceGUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC4890h getDeviceGUIDBytes() {
            Object obj = this.deviceGUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.deviceGUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getDeviceName() {
            Object obj = this.deviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.deviceName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC4890h getDeviceNameBytes() {
            Object obj = this.deviceName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.deviceName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean getPrivateListeningEnabled() {
            return this.privateListeningEnabled_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getRequestUserAgent() {
            Object obj = this.requestUserAgent_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.requestUserAgent_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC4890h getRequestUserAgentBytes() {
            Object obj = this.requestUserAgent_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.requestUserAgent_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public SystemReleaseType getSystemReleaseType() {
            SystemReleaseType systemReleaseTypeForNumber = SystemReleaseType.forNumber(this.systemReleaseType_);
            return systemReleaseTypeForNumber == null ? SystemReleaseType.UNKNOWN : systemReleaseTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getTimeZoneName() {
            Object obj = this.timeZoneName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.timeZoneName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC4890h getTimeZoneNameBytes() {
            Object obj = this.timeZoneName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.timeZoneName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getUuid() {
            Object obj = this.uuid_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.uuid_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC4890h getUuidBytes() {
            Object obj = this.uuid_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.uuid_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasAccountID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDelegateInfoID() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDeviceGUID() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasDeviceName() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasPrivateListeningEnabled() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasRequestUserAgent() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasSystemReleaseType() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasTimeZoneName() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public boolean hasUuid() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable;
            fVar.c(DelegateInfo.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAccountCapabilities(int i10, AccountCapabilities accountCapabilities) {
            accountCapabilities.getClass();
            ensureAccountCapabilitiesIsMutable();
            this.accountCapabilities_.set(i10, Integer.valueOf(accountCapabilities.getNumber()));
            onChanged();
            return this;
        }

        public Builder setAccountID(long j10) {
            this.accountID_ = j10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDelegateInfoID(long j10) {
            this.delegateInfoID_ = j10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDeviceGUID(String str) {
            str.getClass();
            this.deviceGUID_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDeviceGUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.deviceGUID_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDeviceName(String str) {
            str.getClass();
            this.deviceName_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setDeviceNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.deviceName_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setPrivateListeningEnabled(boolean z10) {
            this.privateListeningEnabled_ = z10;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setRequestUserAgent(String str) {
            str.getClass();
            this.requestUserAgent_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setRequestUserAgentBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.requestUserAgent_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSystemReleaseType(SystemReleaseType systemReleaseType) {
            systemReleaseType.getClass();
            this.bitField0_ |= 32;
            this.systemReleaseType_ = systemReleaseType.getNumber();
            onChanged();
            return this;
        }

        public Builder setTimeZoneName(String str) {
            str.getClass();
            this.timeZoneName_ = str;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setTimeZoneNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.timeZoneName_ = abstractC4890h;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setUuid(String str) {
            str.getClass();
            this.uuid_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setUuidBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.uuid_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.uuid_ = "";
            this.deviceGUID_ = "";
            this.deviceName_ = "";
            this.systemReleaseType_ = 0;
            this.requestUserAgent_ = "";
            this.timeZoneName_ = "";
            this.accountCapabilities_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public DelegateInfo build() {
            DelegateInfo delegateInfoBuildPartial = buildPartial();
            if (delegateInfoBuildPartial.isInitialized()) {
                return delegateInfoBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) delegateInfoBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public DelegateInfo buildPartial() {
            DelegateInfo delegateInfo = new DelegateInfo(this);
            buildPartialRepeatedFields(delegateInfo);
            if (this.bitField0_ != 0) {
                buildPartial0(delegateInfo);
            }
            onBuilt();
            return delegateInfo;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public DelegateInfo getDefaultInstanceForType() {
            return DelegateInfo.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.delegateInfoID_ = 0L;
            this.accountID_ = 0L;
            this.uuid_ = "";
            this.deviceGUID_ = "";
            this.deviceName_ = "";
            this.systemReleaseType_ = 0;
            this.requestUserAgent_ = "";
            this.timeZoneName_ = "";
            this.privateListeningEnabled_ = false;
            this.accountCapabilities_ = Collections.EMPTY_LIST;
            this.bitField0_ = 0;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof DelegateInfo) {
                return mergeFrom((DelegateInfo) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(DelegateInfo delegateInfo) {
            if (delegateInfo == DelegateInfo.getDefaultInstance()) {
                return this;
            }
            if (delegateInfo.hasDelegateInfoID()) {
                setDelegateInfoID(delegateInfo.getDelegateInfoID());
            }
            if (delegateInfo.hasAccountID()) {
                setAccountID(delegateInfo.getAccountID());
            }
            if (delegateInfo.hasUuid()) {
                this.uuid_ = delegateInfo.uuid_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (delegateInfo.hasDeviceGUID()) {
                this.deviceGUID_ = delegateInfo.deviceGUID_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (delegateInfo.hasDeviceName()) {
                this.deviceName_ = delegateInfo.deviceName_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (delegateInfo.hasSystemReleaseType()) {
                setSystemReleaseType(delegateInfo.getSystemReleaseType());
            }
            if (delegateInfo.hasRequestUserAgent()) {
                this.requestUserAgent_ = delegateInfo.requestUserAgent_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (delegateInfo.hasTimeZoneName()) {
                this.timeZoneName_ = delegateInfo.timeZoneName_;
                this.bitField0_ |= 128;
                onChanged();
            }
            if (delegateInfo.hasPrivateListeningEnabled()) {
                setPrivateListeningEnabled(delegateInfo.getPrivateListeningEnabled());
            }
            if (!delegateInfo.accountCapabilities_.isEmpty()) {
                if (this.accountCapabilities_.isEmpty()) {
                    this.accountCapabilities_ = delegateInfo.accountCapabilities_;
                    this.bitField0_ &= -513;
                } else {
                    ensureAccountCapabilitiesIsMutable();
                    this.accountCapabilities_.addAll(delegateInfo.accountCapabilities_);
                }
                onChanged();
            }
            mo30mergeUnknownFields(delegateInfo.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.uuid_ = "";
            this.deviceGUID_ = "";
            this.deviceName_ = "";
            this.systemReleaseType_ = 0;
            this.requestUserAgent_ = "";
            this.timeZoneName_ = "";
            this.accountCapabilities_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        switch (iF) {
                            case 0:
                                break;
                            case 8:
                                this.delegateInfoID_ = abstractC4892i.u();
                                this.bitField0_ |= 1;
                                continue;
                            case 16:
                                this.accountID_ = abstractC4892i.H();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.uuid_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.deviceGUID_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                this.deviceName_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iO = abstractC4892i.o();
                                if (SystemReleaseType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(6, iO);
                                } else {
                                    this.systemReleaseType_ = iO;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 58:
                                this.requestUserAgent_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                this.timeZoneName_ = abstractC4892i.m();
                                this.bitField0_ |= 128;
                                continue;
                            case 72:
                                this.privateListeningEnabled_ = abstractC4892i.l();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                int iO2 = abstractC4892i.o();
                                if (AccountCapabilities.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(10, iO2);
                                } else {
                                    ensureAccountCapabilitiesIsMutable();
                                    this.accountCapabilities_.add(Integer.valueOf(iO2));
                                    continue;
                                }
                                break;
                            case 82:
                                int iK = abstractC4892i.k(abstractC4892i.x());
                                while (abstractC4892i.e() > 0) {
                                    int iO3 = abstractC4892i.o();
                                    if (AccountCapabilities.forNumber(iO3) == null) {
                                        mergeUnknownVarintField(10, iO3);
                                    } else {
                                        ensureAccountCapabilitiesIsMutable();
                                        this.accountCapabilities_.add(Integer.valueOf(iO3));
                                    }
                                }
                                abstractC4892i.j(iK);
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SystemReleaseType implements K.c {
        UNKNOWN(0),
        CUSTOMER(1),
        CARRIER(2),
        DEVELOPER(3),
        INTERNAL(4);

        public static final int CARRIER_VALUE = 2;
        public static final int CUSTOMER_VALUE = 1;
        public static final int DEVELOPER_VALUE = 3;
        public static final int INTERNAL_VALUE = 4;
        public static final int UNKNOWN_VALUE = 0;
        private final int value;
        private static final K.d<SystemReleaseType> internalValueMap = new K.d<SystemReleaseType>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemReleaseType m61findValueByNumber(int i10) {
                return SystemReleaseType.forNumber(i10);
            }
        };
        private static final SystemReleaseType[] VALUES = values();

        SystemReleaseType(int i10) {
            this.value = i10;
        }

        public static SystemReleaseType forNumber(int i10) {
            if (i10 == 0) {
                return UNKNOWN;
            }
            if (i10 == 1) {
                return CUSTOMER;
            }
            if (i10 == 2) {
                return CARRIER;
            }
            if (i10 == 3) {
                return DEVELOPER;
            }
            if (i10 != 4) {
                return null;
            }
            return INTERNAL;
        }

        public static final C4908q.e getDescriptor() {
            return DelegateInfo.getDescriptor().r().get(0);
        }

        public static K.d<SystemReleaseType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static SystemReleaseType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemReleaseType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ DelegateInfo(Builder builder) {
        this((I.b<?>) builder);
    }

    public static DelegateInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DelegateInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DelegateInfo) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DelegateInfo parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<DelegateInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DelegateInfo)) {
            return super.equals(obj);
        }
        DelegateInfo delegateInfo = (DelegateInfo) obj;
        if (hasDelegateInfoID() != delegateInfo.hasDelegateInfoID()) {
            return false;
        }
        if ((hasDelegateInfoID() && getDelegateInfoID() != delegateInfo.getDelegateInfoID()) || hasAccountID() != delegateInfo.hasAccountID()) {
            return false;
        }
        if ((hasAccountID() && getAccountID() != delegateInfo.getAccountID()) || hasUuid() != delegateInfo.hasUuid()) {
            return false;
        }
        if ((hasUuid() && !getUuid().equals(delegateInfo.getUuid())) || hasDeviceGUID() != delegateInfo.hasDeviceGUID()) {
            return false;
        }
        if ((hasDeviceGUID() && !getDeviceGUID().equals(delegateInfo.getDeviceGUID())) || hasDeviceName() != delegateInfo.hasDeviceName()) {
            return false;
        }
        if ((hasDeviceName() && !getDeviceName().equals(delegateInfo.getDeviceName())) || hasSystemReleaseType() != delegateInfo.hasSystemReleaseType()) {
            return false;
        }
        if ((hasSystemReleaseType() && this.systemReleaseType_ != delegateInfo.systemReleaseType_) || hasRequestUserAgent() != delegateInfo.hasRequestUserAgent()) {
            return false;
        }
        if ((hasRequestUserAgent() && !getRequestUserAgent().equals(delegateInfo.getRequestUserAgent())) || hasTimeZoneName() != delegateInfo.hasTimeZoneName()) {
            return false;
        }
        if ((!hasTimeZoneName() || getTimeZoneName().equals(delegateInfo.getTimeZoneName())) && hasPrivateListeningEnabled() == delegateInfo.hasPrivateListeningEnabled()) {
            return (!hasPrivateListeningEnabled() || getPrivateListeningEnabled() == delegateInfo.getPrivateListeningEnabled()) && this.accountCapabilities_.equals(delegateInfo.accountCapabilities_) && getUnknownFields().equals(delegateInfo.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AccountCapabilities getAccountCapabilities(int i10) {
        return accountCapabilities_converter_.convert(this.accountCapabilities_.get(i10));
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public int getAccountCapabilitiesCount() {
        return this.accountCapabilities_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public List<AccountCapabilities> getAccountCapabilitiesList() {
        return new K.h(this.accountCapabilities_, accountCapabilities_converter_);
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public long getAccountID() {
        return this.accountID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public long getDelegateInfoID() {
        return this.delegateInfoID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getDeviceGUID() {
        Object obj = this.deviceGUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.deviceGUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC4890h getDeviceGUIDBytes() {
        Object obj = this.deviceGUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.deviceGUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getDeviceName() {
        Object obj = this.deviceName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.deviceName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC4890h getDeviceNameBytes() {
        Object obj = this.deviceName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.deviceName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<DelegateInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean getPrivateListeningEnabled() {
        return this.privateListeningEnabled_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getRequestUserAgent() {
        Object obj = this.requestUserAgent_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.requestUserAgent_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC4890h getRequestUserAgentBytes() {
        Object obj = this.requestUserAgent_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.requestUserAgent_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM = (this.bitField0_ & 1) != 0 ? AbstractC4896k.m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM += AbstractC4896k.t(2, this.accountID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM += I.computeStringSize(3, this.uuid_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM += I.computeStringSize(4, this.deviceGUID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM += I.computeStringSize(5, this.deviceName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM += AbstractC4896k.f(6, this.systemReleaseType_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM += I.computeStringSize(7, this.requestUserAgent_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM += I.computeStringSize(8, this.timeZoneName_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM += AbstractC4896k.b(9);
        }
        int iL = 0;
        for (int i11 = 0; i11 < this.accountCapabilities_.size(); i11++) {
            iL += AbstractC4896k.l(this.accountCapabilities_.get(i11).intValue());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + this.accountCapabilities_.size() + iM + iL;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public SystemReleaseType getSystemReleaseType() {
        SystemReleaseType systemReleaseTypeForNumber = SystemReleaseType.forNumber(this.systemReleaseType_);
        return systemReleaseTypeForNumber == null ? SystemReleaseType.UNKNOWN : systemReleaseTypeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getTimeZoneName() {
        Object obj = this.timeZoneName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.timeZoneName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC4890h getTimeZoneNameBytes() {
        Object obj = this.timeZoneName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.timeZoneName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getUuid() {
        Object obj = this.uuid_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.uuid_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC4890h getUuidBytes() {
        Object obj = this.uuid_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.uuid_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasAccountID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDelegateInfoID() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDeviceGUID() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasDeviceName() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasPrivateListeningEnabled() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasRequestUserAgent() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasSystemReleaseType() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasTimeZoneName() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public boolean hasUuid() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDelegateInfoID()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(getDelegateInfoID());
        }
        if (hasAccountID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getAccountID());
        }
        if (hasUuid()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getUuid().hashCode();
        }
        if (hasDeviceGUID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getDeviceGUID().hashCode();
        }
        if (hasDeviceName()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getDeviceName().hashCode();
        }
        if (hasSystemReleaseType()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + this.systemReleaseType_;
        }
        if (hasRequestUserAgent()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getRequestUserAgent().hashCode();
        }
        if (hasTimeZoneName()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getTimeZoneName().hashCode();
        }
        if (hasPrivateListeningEnabled()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + K.b(getPrivateListeningEnabled());
        }
        if (getAccountCapabilitiesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + this.accountCapabilities_.hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable;
        fVar.c(DelegateInfo.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new DelegateInfo();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.T(2, this.accountID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.uuid_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.deviceGUID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            I.writeString(abstractC4896k, 5, this.deviceName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.H(6, this.systemReleaseType_);
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 7, this.requestUserAgent_);
        }
        if ((this.bitField0_ & 128) != 0) {
            I.writeString(abstractC4896k, 8, this.timeZoneName_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.x(9, this.privateListeningEnabled_);
        }
        for (int i10 = 0; i10 < this.accountCapabilities_.size(); i10++) {
            abstractC4896k.H(10, this.accountCapabilities_.get(i10).intValue());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private DelegateInfo(I.b<?> bVar) {
        super(bVar);
        this.delegateInfoID_ = 0L;
        this.accountID_ = 0L;
        this.uuid_ = "";
        this.deviceGUID_ = "";
        this.deviceName_ = "";
        this.systemReleaseType_ = 0;
        this.requestUserAgent_ = "";
        this.timeZoneName_ = "";
        this.privateListeningEnabled_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DelegateInfo delegateInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(delegateInfo);
    }

    public static DelegateInfo parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static DelegateInfo parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (DelegateInfo) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static DelegateInfo parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public DelegateInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static DelegateInfo parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DelegateInfo parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static DelegateInfo parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static DelegateInfo parseFrom(InputStream inputStream) throws IOException {
        return (DelegateInfo) I.parseWithIOException(PARSER, inputStream);
    }

    public static DelegateInfo parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (DelegateInfo) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static DelegateInfo parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (DelegateInfo) I.parseWithIOException(PARSER, abstractC4892i);
    }

    private DelegateInfo() {
        this.delegateInfoID_ = 0L;
        this.accountID_ = 0L;
        this.uuid_ = "";
        this.deviceGUID_ = "";
        this.deviceName_ = "";
        this.systemReleaseType_ = 0;
        this.requestUserAgent_ = "";
        this.timeZoneName_ = "";
        this.privateListeningEnabled_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.uuid_ = "";
        this.deviceGUID_ = "";
        this.deviceName_ = "";
        this.systemReleaseType_ = 0;
        this.requestUserAgent_ = "";
        this.timeZoneName_ = "";
        this.accountCapabilities_ = Collections.EMPTY_LIST;
    }

    public static DelegateInfo parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (DelegateInfo) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
