package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegateInfo extends AbstractC17945I implements DelegateInfoOrBuilder {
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
    private static final C17949K.h.a<Integer, AccountCapabilities> accountCapabilities_converter_ = new C17949K.h.a<Integer, AccountCapabilities>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.1
        @Override // com.google.protobuf.C17949K.h.a
        public AccountCapabilities convert(Integer num) {
            AccountCapabilities accountCapabilitiesForNumber = AccountCapabilities.forNumber(num.intValue());
            return accountCapabilitiesForNumber == null ? AccountCapabilities.NONE : accountCapabilitiesForNumber;
        }
    };
    private static final DelegateInfo DEFAULT_INSTANCE = new DelegateInfo();

    @Deprecated
    public static final InterfaceC18012s0<DelegateInfo> PARSER = new AbstractC17979c<DelegateInfo>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.2
        @Override // com.google.protobuf.InterfaceC18012s0
        public DelegateInfo parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = DelegateInfo.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public enum AccountCapabilities implements C17949K.c {
        NONE(0),
        CATALOG_PLAYBACK(1),
        DELEGATION(2);

        public static final int CATALOG_PLAYBACK_VALUE = 1;
        public static final int DELEGATION_VALUE = 2;
        public static final int NONE_VALUE = 0;
        private final int value;
        private static final C17949K.d<AccountCapabilities> internalValueMap = new C17949K.d<AccountCapabilities>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AccountCapabilities m32365findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return DelegateInfo.getDescriptor().m23947r().get(1);
        }

        public static C17949K.d<AccountCapabilities> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static AccountCapabilities valueOf(int i10) {
            return forNumber(i10);
        }

        public static AccountCapabilities valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements DelegateInfoOrBuilder {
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

        public static final C18007q.b getDescriptor() {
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
            return new C17949K.h(this.accountCapabilities_, DelegateInfo.accountCapabilities_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getAccountID() {
            return this.accountID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getDeviceGUID() {
            Object obj = this.deviceGUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.deviceGUID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC17989h getDeviceGUIDBytes() {
            Object obj = this.deviceGUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.deviceGUID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getDeviceName() {
            Object obj = this.deviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.deviceName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC17989h getDeviceNameBytes() {
            Object obj = this.deviceName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.deviceName_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.requestUserAgent_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC17989h getRequestUserAgentBytes() {
            Object obj = this.requestUserAgent_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.requestUserAgent_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.timeZoneName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC17989h getTimeZoneNameBytes() {
            Object obj = this.timeZoneName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.timeZoneName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public String getUuid() {
            Object obj = this.uuid_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.uuid_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
        public AbstractC17989h getUuidBytes() {
            Object obj = this.uuid_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.uuid_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable;
            fVar.m23256c(DelegateInfo.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setDeviceGUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.deviceGUID_ = abstractC17989h;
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

        public Builder setDeviceNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.deviceName_ = abstractC17989h;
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

        public Builder setRequestUserAgentBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.requestUserAgent_ = abstractC17989h;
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

        public Builder setTimeZoneNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.timeZoneName_ = abstractC17989h;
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

        public Builder setUuidBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.uuid_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public DelegateInfo build() {
            DelegateInfo delegateInfoBuildPartial = buildPartial();
            if (delegateInfoBuildPartial.isInitialized()) {
                return delegateInfoBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) delegateInfoBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public DelegateInfo buildPartial() {
            DelegateInfo delegateInfo = new DelegateInfo(this);
            buildPartialRepeatedFields(delegateInfo);
            if (this.bitField0_ != 0) {
                buildPartial0(delegateInfo);
            }
            onBuilt();
            return delegateInfo;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public DelegateInfo getDefaultInstanceForType() {
            return DelegateInfo.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof DelegateInfo) {
                return mergeFrom((DelegateInfo) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(delegateInfo.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.uuid_ = "";
            this.deviceGUID_ = "";
            this.deviceName_ = "";
            this.systemReleaseType_ = 0;
            this.requestUserAgent_ = "";
            this.timeZoneName_ = "";
            this.accountCapabilities_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 8:
                                this.delegateInfoID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 1;
                                continue;
                            case 16:
                                this.accountID_ = abstractC17991i.mo23463H();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.uuid_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.deviceGUID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                this.deviceName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (SystemReleaseType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(6, iMo23475o);
                                } else {
                                    this.systemReleaseType_ = iMo23475o;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 58:
                                this.requestUserAgent_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                this.timeZoneName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 128;
                                continue;
                            case 72:
                                this.privateListeningEnabled_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (AccountCapabilities.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(10, iMo23475o2);
                                } else {
                                    ensureAccountCapabilitiesIsMutable();
                                    this.accountCapabilities_.add(Integer.valueOf(iMo23475o2));
                                    continue;
                                }
                                break;
                            case 82:
                                int iMo23471k = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                while (abstractC17991i.mo23467e() > 0) {
                                    int iMo23475o3 = abstractC17991i.mo23475o();
                                    if (AccountCapabilities.forNumber(iMo23475o3) == null) {
                                        mergeUnknownVarintField(10, iMo23475o3);
                                    } else {
                                        ensureAccountCapabilitiesIsMutable();
                                        this.accountCapabilities_.add(Integer.valueOf(iMo23475o3));
                                    }
                                }
                                abstractC17991i.mo23470j(iMo23471k);
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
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
    public enum SystemReleaseType implements C17949K.c {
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
        private static final C17949K.d<SystemReleaseType> internalValueMap = new C17949K.d<SystemReleaseType>() { // from class: com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemReleaseType m32366findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return DelegateInfo.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SystemReleaseType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static SystemReleaseType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemReleaseType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ DelegateInfo(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static DelegateInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DelegateInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DelegateInfo parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<DelegateInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        return new C17949K.h(this.accountCapabilities_, accountCapabilities_converter_);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.deviceGUID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC17989h getDeviceGUIDBytes() {
        Object obj = this.deviceGUID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.deviceGUID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getDeviceName() {
        Object obj = this.deviceName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.deviceName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC17989h getDeviceNameBytes() {
        Object obj = this.deviceName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.deviceName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<DelegateInfo> getParserForType() {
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.requestUserAgent_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC17989h getRequestUserAgentBytes() {
        Object obj = this.requestUserAgent_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.requestUserAgent_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23570m = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23570m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23570m += AbstractC17995k.m23577t(2, this.accountID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(3, this.uuid_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(4, this.deviceGUID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(5, this.deviceName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23570m += AbstractC17995k.m23563f(6, this.systemReleaseType_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(7, this.requestUserAgent_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(8, this.timeZoneName_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23570m += AbstractC17995k.m23559b(9);
        }
        int iM23569l = 0;
        for (int i11 = 0; i11 < this.accountCapabilities_.size(); i11++) {
            iM23569l += AbstractC17995k.m23569l(this.accountCapabilities_.get(i11).intValue());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + this.accountCapabilities_.size() + iM23570m + iM23569l;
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.timeZoneName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC17989h getTimeZoneNameBytes() {
        Object obj = this.timeZoneName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.timeZoneName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public String getUuid() {
        Object obj = this.uuid_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.uuid_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder
    public AbstractC17989h getUuidBytes() {
        Object obj = this.uuid_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.uuid_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDelegateInfoID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23278c(getDelegateInfoID());
        }
        if (hasAccountID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23278c(getAccountID());
        }
        if (hasUuid()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getUuid().hashCode();
        }
        if (hasDeviceGUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getDeviceGUID().hashCode();
        }
        if (hasDeviceName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getDeviceName().hashCode();
        }
        if (hasSystemReleaseType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + this.systemReleaseType_;
        }
        if (hasRequestUserAgent()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getRequestUserAgent().hashCode();
        }
        if (hasTimeZoneName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getTimeZoneName().hashCode();
        }
        if (hasPrivateListeningEnabled()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + C17949K.m23277b(getPrivateListeningEnabled());
        }
        if (getAccountCapabilitiesCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + this.accountCapabilities_.hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable;
        fVar.m23256c(DelegateInfo.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new DelegateInfo();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23598T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23598T(2, this.accountID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.uuid_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.deviceGUID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.deviceName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23586H(6, this.systemReleaseType_);
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.requestUserAgent_);
        }
        if ((this.bitField0_ & 128) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 8, this.timeZoneName_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC17995k.mo23602x(9, this.privateListeningEnabled_);
        }
        for (int i10 = 0; i10 < this.accountCapabilities_.size(); i10++) {
            abstractC17995k.mo23586H(10, this.accountCapabilities_.get(i10).intValue());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private DelegateInfo(AbstractC17945I.b<?> bVar) {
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

    public static DelegateInfo parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static DelegateInfo parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static DelegateInfo parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public DelegateInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static DelegateInfo parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DelegateInfo parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static DelegateInfo parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static DelegateInfo parseFrom(InputStream inputStream) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static DelegateInfo parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static DelegateInfo parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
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

    public static DelegateInfo parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (DelegateInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
