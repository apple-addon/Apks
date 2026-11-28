package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DeviceInfoMessageProtobuf extends I implements DeviceInfoMessageProtobufOrBuilder {
    public static final int AIRPLAYGROUPID_FIELD_NUMBER = 42;
    public static final int AIRPLAYRECEIVERS_FIELD_NUMBER = 33;
    public static final int ALLCLUSTEREDDEVICES_FIELD_NUMBER = 48;
    public static final int ALLOWSPAIRING_FIELD_NUMBER = 10;
    public static final int APPLICATIONBUNDLEIDENTIFIER_FIELD_NUMBER = 5;
    public static final int APPLICATIONBUNDLEVERSION_FIELD_NUMBER = 6;
    public static final int BLUETOOTHADDRESS_FIELD_NUMBER = 16;
    public static final int CLUSTEREDDEVICES_FIELD_NUMBER = 44;
    public static final int CLUSTERID_FIELD_NUMBER = 35;
    public static final int CLUSTERLEADERID_FIELD_NUMBER = 36;
    public static final int CLUSTERTYPE_FIELD_NUMBER = 37;
    public static final int COMPUTERNAME_FIELD_NUMBER = 50;
    public static final int CONFIGUREDCLUSTERSIZE_FIELD_NUMBER = 51;
    public static final int CONNECTED_FIELD_NUMBER = 11;
    public static final int DEVICECLASS_FIELD_NUMBER = 21;
    public static final int DEVICEUID_FIELD_NUMBER = 19;
    public static final int GROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER = 46;
    public static final int GROUPEDDEVICES_FIELD_NUMBER = 28;
    public static final int GROUPNAME_FIELD_NUMBER = 27;
    public static final int GROUPUID_FIELD_NUMBER = 26;
    public static final int ISAIRPLAYACTIVE_FIELD_NUMBER = 30;
    public static final int ISCLUSTERAWARE_FIELD_NUMBER = 38;
    public static final int ISCLUSTERLEADER_FIELD_NUMBER = 55;
    public static final int ISGROUPLEADER_FIELD_NUMBER = 29;
    public static final int ISPROXYGROUPPLAYER_FIELD_NUMBER = 24;
    public static final int LASTKNOWNCLUSTERTYPE_FIELD_NUMBER = 47;
    public static final int LASTSUPPORTEDMESSAGETYPE_FIELD_NUMBER = 8;
    public static final int LEADERDEVICEINFO_FIELD_NUMBER = 54;
    public static final int LINKAGENT_FIELD_NUMBER = 34;
    public static final int LOCALIZEDMODELNAME_FIELD_NUMBER = 3;
    public static final int LOGICALDEVICECOUNT_FIELD_NUMBER = 22;
    public static final int MANAGEDCONFIGDEVICEID_FIELD_NUMBER = 20;
    public static final int MODELID_FIELD_NUMBER = 39;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int PARENTGROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER = 45;
    public static final int PREFERREDENCODING_FIELD_NUMBER = 52;
    public static final int PROTOCOLVERSION_FIELD_NUMBER = 7;
    public static final int ROUTINGCONTEXTID_FIELD_NUMBER = 41;
    public static final int SENDERDEFAULTGROUPUID_FIELD_NUMBER = 32;
    public static final int SHAREDQUEUEVERSION_FIELD_NUMBER = 17;
    public static final int SUPPORTSACL_FIELD_NUMBER = 13;
    public static final int SUPPORTSEXTENDEDMOTION_FIELD_NUMBER = 15;
    public static final int SUPPORTSMULTIPLAYER_FIELD_NUMBER = 40;
    public static final int SUPPORTSOUTPUTCONTEXTSYNC_FIELD_NUMBER = 49;
    public static final int SUPPORTSSHAREDQUEUE_FIELD_NUMBER = 14;
    public static final int SUPPORTSSYSTEMPAIRING_FIELD_NUMBER = 9;
    public static final int SYSTEMBOOKSAPPLICATION_FIELD_NUMBER = 43;
    public static final int SYSTEMBUILDVERSION_FIELD_NUMBER = 4;
    public static final int SYSTEMMEDIAAPPLICATION_FIELD_NUMBER = 12;
    public static final int SYSTEMPODCASTAPPLICATION_FIELD_NUMBER = 31;
    public static final int TIGHTLYSYNCEDGROUP_FIELD_NUMBER = 23;
    public static final int TIGHTSYNCUID_FIELD_NUMBER = 25;
    public static final int UNIQUEIDENTIFIER_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object airPlayGroupID_;
    private Q airplayReceivers_;
    private List<DeviceInfoMessageProtobuf> allClusteredDevices_;
    private boolean allowsPairing_;
    private volatile Object applicationBundleIdentifier_;
    private volatile Object applicationBundleVersion_;
    private int bitField0_;
    private int bitField1_;
    private AbstractC4890h bluetoothAddress_;
    private volatile Object clusterID_;
    private volatile Object clusterLeaderID_;
    private int clusterType_;
    private List<DeviceInfoMessageProtobuf> clusteredDevices_;
    private volatile Object computerName_;
    private int configuredClusterSize_;
    private boolean connected_;
    private int deviceClass_;
    private volatile Object deviceUID_;
    private boolean groupContainsDiscoverableGroupLeader_;
    private volatile Object groupName_;
    private volatile Object groupUID_;
    private List<DeviceInfoMessageProtobuf> groupedDevices_;
    private boolean isAirplayActive_;
    private boolean isClusterAware_;
    private boolean isClusterLeader_;
    private boolean isGroupLeader_;
    private boolean isProxyGroupPlayer_;
    private int lastKnownClusterType_;
    private int lastSupportedMessageType_;
    private DeviceInfoMessageProtobuf leaderDeviceInfo_;
    private volatile Object linkAgent_;
    private volatile Object localizedModelName_;
    private int logicalDeviceCount_;
    private volatile Object managedConfigDeviceID_;
    private byte memoizedIsInitialized;
    private volatile Object modelID_;
    private volatile Object name_;
    private boolean parentGroupContainsDiscoverableGroupLeader_;
    private int preferredEncoding_;
    private long protocolVersion_;
    private volatile Object routingContextID_;
    private volatile Object senderDefaultGroupUID_;
    private int sharedQueueVersion_;
    private boolean supportsACL_;
    private boolean supportsExtendedMotion_;
    private boolean supportsMultiplayer_;
    private boolean supportsOutputContextSync_;
    private boolean supportsSharedQueue_;
    private boolean supportsSystemPairing_;
    private volatile Object systemBooksApplication_;
    private volatile Object systemBuildVersion_;
    private volatile Object systemMediaApplication_;
    private volatile Object systemPodcastApplication_;
    private volatile Object tightSyncUID_;
    private boolean tightlySyncedGroup_;
    private volatile Object uniqueIdentifier_;
    private static final DeviceInfoMessageProtobuf DEFAULT_INSTANCE = new DeviceInfoMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<DeviceInfoMessageProtobuf> PARSER = new AbstractC4880c<DeviceInfoMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public DeviceInfoMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = DeviceInfoMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements DeviceInfoMessageProtobufOrBuilder {
        private Object airPlayGroupID_;
        private Q airplayReceivers_;
        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> allClusteredDevicesBuilder_;
        private List<DeviceInfoMessageProtobuf> allClusteredDevices_;
        private boolean allowsPairing_;
        private Object applicationBundleIdentifier_;
        private Object applicationBundleVersion_;
        private int bitField0_;
        private int bitField1_;
        private AbstractC4890h bluetoothAddress_;
        private Object clusterID_;
        private Object clusterLeaderID_;
        private int clusterType_;
        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> clusteredDevicesBuilder_;
        private List<DeviceInfoMessageProtobuf> clusteredDevices_;
        private Object computerName_;
        private int configuredClusterSize_;
        private boolean connected_;
        private int deviceClass_;
        private Object deviceUID_;
        private boolean groupContainsDiscoverableGroupLeader_;
        private Object groupName_;
        private Object groupUID_;
        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> groupedDevicesBuilder_;
        private List<DeviceInfoMessageProtobuf> groupedDevices_;
        private boolean isAirplayActive_;
        private boolean isClusterAware_;
        private boolean isClusterLeader_;
        private boolean isGroupLeader_;
        private boolean isProxyGroupPlayer_;
        private int lastKnownClusterType_;
        private int lastSupportedMessageType_;
        private C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> leaderDeviceInfoBuilder_;
        private DeviceInfoMessageProtobuf leaderDeviceInfo_;
        private Object linkAgent_;
        private Object localizedModelName_;
        private int logicalDeviceCount_;
        private Object managedConfigDeviceID_;
        private Object modelID_;
        private Object name_;
        private boolean parentGroupContainsDiscoverableGroupLeader_;
        private int preferredEncoding_;
        private long protocolVersion_;
        private Object routingContextID_;
        private Object senderDefaultGroupUID_;
        private int sharedQueueVersion_;
        private boolean supportsACL_;
        private boolean supportsExtendedMotion_;
        private boolean supportsMultiplayer_;
        private boolean supportsOutputContextSync_;
        private boolean supportsSharedQueue_;
        private boolean supportsSystemPairing_;
        private Object systemBooksApplication_;
        private Object systemBuildVersion_;
        private Object systemMediaApplication_;
        private Object systemPodcastApplication_;
        private Object tightSyncUID_;
        private boolean tightlySyncedGroup_;
        private Object uniqueIdentifier_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                deviceInfoMessageProtobuf.uniqueIdentifier_ = this.uniqueIdentifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                deviceInfoMessageProtobuf.name_ = this.name_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                deviceInfoMessageProtobuf.localizedModelName_ = this.localizedModelName_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                deviceInfoMessageProtobuf.systemBuildVersion_ = this.systemBuildVersion_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                deviceInfoMessageProtobuf.applicationBundleIdentifier_ = this.applicationBundleIdentifier_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                deviceInfoMessageProtobuf.applicationBundleVersion_ = this.applicationBundleVersion_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                deviceInfoMessageProtobuf.protocolVersion_ = this.protocolVersion_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                deviceInfoMessageProtobuf.lastSupportedMessageType_ = this.lastSupportedMessageType_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                deviceInfoMessageProtobuf.supportsSystemPairing_ = this.supportsSystemPairing_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                deviceInfoMessageProtobuf.allowsPairing_ = this.allowsPairing_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                deviceInfoMessageProtobuf.connected_ = this.connected_;
                i10 |= 1024;
            }
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                deviceInfoMessageProtobuf.systemMediaApplication_ = this.systemMediaApplication_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                deviceInfoMessageProtobuf.supportsACL_ = this.supportsACL_;
                i10 |= 4096;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                deviceInfoMessageProtobuf.supportsSharedQueue_ = this.supportsSharedQueue_;
                i10 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                deviceInfoMessageProtobuf.supportsExtendedMotion_ = this.supportsExtendedMotion_;
                i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                deviceInfoMessageProtobuf.bluetoothAddress_ = this.bluetoothAddress_;
                i10 |= 32768;
            }
            if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                deviceInfoMessageProtobuf.sharedQueueVersion_ = this.sharedQueueVersion_;
                i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                deviceInfoMessageProtobuf.deviceUID_ = this.deviceUID_;
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                deviceInfoMessageProtobuf.managedConfigDeviceID_ = this.managedConfigDeviceID_;
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                deviceInfoMessageProtobuf.deviceClass_ = this.deviceClass_;
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                deviceInfoMessageProtobuf.logicalDeviceCount_ = this.logicalDeviceCount_;
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                deviceInfoMessageProtobuf.tightlySyncedGroup_ = this.tightlySyncedGroup_;
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                deviceInfoMessageProtobuf.isProxyGroupPlayer_ = this.isProxyGroupPlayer_;
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                deviceInfoMessageProtobuf.tightSyncUID_ = this.tightSyncUID_;
                i10 |= 8388608;
            }
            if ((i11 & 16777216) != 0) {
                deviceInfoMessageProtobuf.groupUID_ = this.groupUID_;
                i10 |= 16777216;
            }
            if ((i11 & 33554432) != 0) {
                deviceInfoMessageProtobuf.groupName_ = this.groupName_;
                i10 |= 33554432;
            }
            if ((i11 & 134217728) != 0) {
                deviceInfoMessageProtobuf.isGroupLeader_ = this.isGroupLeader_;
                i10 |= 67108864;
            }
            if ((i11 & 268435456) != 0) {
                deviceInfoMessageProtobuf.isAirplayActive_ = this.isAirplayActive_;
                i10 |= 134217728;
            }
            if ((i11 & 536870912) != 0) {
                deviceInfoMessageProtobuf.systemPodcastApplication_ = this.systemPodcastApplication_;
                i10 |= 268435456;
            }
            if ((i11 & C.BUFFER_FLAG_ENCRYPTED) != 0) {
                deviceInfoMessageProtobuf.senderDefaultGroupUID_ = this.senderDefaultGroupUID_;
                i10 |= 536870912;
            }
            deviceInfoMessageProtobuf.bitField0_ |= i10;
        }

        private void buildPartial1(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            int i10;
            int i11 = this.bitField1_;
            int i12 = 0;
            if ((i11 & 1) != 0) {
                deviceInfoMessageProtobuf.linkAgent_ = this.linkAgent_;
                i10 = C.BUFFER_FLAG_ENCRYPTED;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                deviceInfoMessageProtobuf.clusterID_ = this.clusterID_;
                i10 |= Integer.MIN_VALUE;
            }
            if ((i11 & 4) != 0) {
                deviceInfoMessageProtobuf.clusterLeaderID_ = this.clusterLeaderID_;
                i12 = 1;
            }
            if ((i11 & 8) != 0) {
                deviceInfoMessageProtobuf.clusterType_ = this.clusterType_;
                i12 |= 2;
            }
            if ((i11 & 16) != 0) {
                deviceInfoMessageProtobuf.isClusterAware_ = this.isClusterAware_;
                i12 |= 4;
            }
            if ((i11 & 32) != 0) {
                deviceInfoMessageProtobuf.modelID_ = this.modelID_;
                i12 |= 8;
            }
            if ((i11 & 64) != 0) {
                deviceInfoMessageProtobuf.supportsMultiplayer_ = this.supportsMultiplayer_;
                i12 |= 16;
            }
            if ((i11 & 128) != 0) {
                deviceInfoMessageProtobuf.routingContextID_ = this.routingContextID_;
                i12 |= 32;
            }
            if ((i11 & 256) != 0) {
                deviceInfoMessageProtobuf.airPlayGroupID_ = this.airPlayGroupID_;
                i12 |= 64;
            }
            if ((i11 & 512) != 0) {
                deviceInfoMessageProtobuf.systemBooksApplication_ = this.systemBooksApplication_;
                i12 |= 128;
            }
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                deviceInfoMessageProtobuf.parentGroupContainsDiscoverableGroupLeader_ = this.parentGroupContainsDiscoverableGroupLeader_;
                i12 |= 256;
            }
            if ((i11 & 4096) != 0) {
                deviceInfoMessageProtobuf.groupContainsDiscoverableGroupLeader_ = this.groupContainsDiscoverableGroupLeader_;
                i12 |= 512;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                deviceInfoMessageProtobuf.lastKnownClusterType_ = this.lastKnownClusterType_;
                i12 |= 1024;
            }
            if ((i11 & 32768) != 0) {
                deviceInfoMessageProtobuf.supportsOutputContextSync_ = this.supportsOutputContextSync_;
                i12 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                deviceInfoMessageProtobuf.computerName_ = this.computerName_;
                i12 |= 4096;
            }
            if ((131072 & i11) != 0) {
                deviceInfoMessageProtobuf.configuredClusterSize_ = this.configuredClusterSize_;
                i12 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((262144 & i11) != 0) {
                deviceInfoMessageProtobuf.preferredEncoding_ = this.preferredEncoding_;
                i12 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((524288 & i11) != 0) {
                C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
                deviceInfoMessageProtobuf.leaderDeviceInfo_ = c10 == null ? this.leaderDeviceInfo_ : (DeviceInfoMessageProtobuf) c10.b();
                i12 |= 32768;
            }
            if ((i11 & 1048576) != 0) {
                deviceInfoMessageProtobuf.isClusterLeader_ = this.isClusterLeader_;
                i12 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            deviceInfoMessageProtobuf.bitField0_ |= i10;
            deviceInfoMessageProtobuf.bitField1_ |= i12;
        }

        private void buildPartialRepeatedFields(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                if ((this.bitField0_ & 67108864) != 0) {
                    this.groupedDevices_ = Collections.unmodifiableList(this.groupedDevices_);
                    this.bitField0_ &= -67108865;
                }
                deviceInfoMessageProtobuf.groupedDevices_ = this.groupedDevices_;
            } else {
                deviceInfoMessageProtobuf.groupedDevices_ = z0Var.g();
            }
            if ((this.bitField0_ & Integer.MIN_VALUE) != 0) {
                this.airplayReceivers_ = this.airplayReceivers_.o();
                this.bitField0_ &= Log.LOG_LEVEL_OFF;
            }
            deviceInfoMessageProtobuf.airplayReceivers_ = this.airplayReceivers_;
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var2 = this.clusteredDevicesBuilder_;
            if (z0Var2 == null) {
                if ((this.bitField1_ & 1024) != 0) {
                    this.clusteredDevices_ = Collections.unmodifiableList(this.clusteredDevices_);
                    this.bitField1_ &= -1025;
                }
                deviceInfoMessageProtobuf.clusteredDevices_ = this.clusteredDevices_;
            } else {
                deviceInfoMessageProtobuf.clusteredDevices_ = z0Var2.g();
            }
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var3 = this.allClusteredDevicesBuilder_;
            if (z0Var3 != null) {
                deviceInfoMessageProtobuf.allClusteredDevices_ = z0Var3.g();
                return;
            }
            if ((this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                this.allClusteredDevices_ = Collections.unmodifiableList(this.allClusteredDevices_);
                this.bitField1_ &= -16385;
            }
            deviceInfoMessageProtobuf.allClusteredDevices_ = this.allClusteredDevices_;
        }

        private void ensureAirplayReceiversIsMutable() {
            if ((this.bitField0_ & Integer.MIN_VALUE) == 0) {
                this.airplayReceivers_ = new P(this.airplayReceivers_);
                this.bitField0_ |= Integer.MIN_VALUE;
            }
        }

        private void ensureAllClusteredDevicesIsMutable() {
            if ((this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                this.allClusteredDevices_ = new ArrayList(this.allClusteredDevices_);
                this.bitField1_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
        }

        private void ensureClusteredDevicesIsMutable() {
            if ((this.bitField1_ & 1024) == 0) {
                this.clusteredDevices_ = new ArrayList(this.clusteredDevices_);
                this.bitField1_ |= 1024;
            }
        }

        private void ensureGroupedDevicesIsMutable() {
            if ((this.bitField0_ & 67108864) == 0) {
                this.groupedDevices_ = new ArrayList(this.groupedDevices_);
                this.bitField0_ |= 67108864;
            }
        }

        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesFieldBuilder() {
            if (this.allClusteredDevicesBuilder_ == null) {
                this.allClusteredDevicesBuilder_ = new z0<>(this.allClusteredDevices_, (this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0, getParentForChildren(), isClean());
                this.allClusteredDevices_ = null;
            }
            return this.allClusteredDevicesBuilder_;
        }

        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesFieldBuilder() {
            if (this.clusteredDevicesBuilder_ == null) {
                this.clusteredDevicesBuilder_ = new z0<>(this.clusteredDevices_, (this.bitField1_ & 1024) != 0, getParentForChildren(), isClean());
                this.clusteredDevices_ = null;
            }
            return this.clusteredDevicesBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor;
        }

        private z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesFieldBuilder() {
            if (this.groupedDevicesBuilder_ == null) {
                this.groupedDevicesBuilder_ = new z0<>(this.groupedDevices_, (this.bitField0_ & 67108864) != 0, getParentForChildren(), isClean());
                this.groupedDevices_ = null;
            }
            return this.groupedDevicesBuilder_;
        }

        private C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> getLeaderDeviceInfoFieldBuilder() {
            if (this.leaderDeviceInfoBuilder_ == null) {
                this.leaderDeviceInfoBuilder_ = new C0<>(getLeaderDeviceInfo(), getParentForChildren(), isClean());
                this.leaderDeviceInfo_ = null;
            }
            return this.leaderDeviceInfoBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getGroupedDevicesFieldBuilder();
                getClusteredDevicesFieldBuilder();
                getAllClusteredDevicesFieldBuilder();
                getLeaderDeviceInfoFieldBuilder();
            }
        }

        public Builder addAirplayReceivers(String str) {
            str.getClass();
            ensureAirplayReceiversIsMutable();
            this.airplayReceivers_.add(str);
            onChanged();
            return this;
        }

        public Builder addAirplayReceiversBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureAirplayReceiversIsMutable();
            this.airplayReceivers_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addAllAirplayReceivers(Iterable<String> iterable) {
            ensureAirplayReceiversIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.airplayReceivers_);
            onChanged();
            return this;
        }

        public Builder addAllAllClusteredDevices(Iterable<? extends DeviceInfoMessageProtobuf> iterable) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureAllClusteredDevicesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.allClusteredDevices_);
            onChanged();
            return this;
        }

        public Builder addAllClusteredDevices(Iterable<? extends DeviceInfoMessageProtobuf> iterable) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureClusteredDevicesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.clusteredDevices_);
            onChanged();
            return this;
        }

        public Builder addAllClusteredDevicesBuilder() {
            return (Builder) getAllClusteredDevicesFieldBuilder().d(DeviceInfoMessageProtobuf.getDefaultInstance());
        }

        public Builder addAllGroupedDevices(Iterable<? extends DeviceInfoMessageProtobuf> iterable) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureGroupedDevicesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.groupedDevices_);
            onChanged();
            return this;
        }

        public Builder addClusteredDevices(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.f(deviceInfoMessageProtobuf);
                return this;
            }
            deviceInfoMessageProtobuf.getClass();
            ensureClusteredDevicesIsMutable();
            this.clusteredDevices_.add(deviceInfoMessageProtobuf);
            onChanged();
            return this;
        }

        public Builder addClusteredDevicesBuilder() {
            return (Builder) getClusteredDevicesFieldBuilder().d(DeviceInfoMessageProtobuf.getDefaultInstance());
        }

        public Builder addGroupedDevices(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var != null) {
                z0Var.f(deviceInfoMessageProtobuf);
                return this;
            }
            deviceInfoMessageProtobuf.getClass();
            ensureGroupedDevicesIsMutable();
            this.groupedDevices_.add(deviceInfoMessageProtobuf);
            onChanged();
            return this;
        }

        public Builder addGroupedDevicesBuilder() {
            return (Builder) getGroupedDevicesFieldBuilder().d(DeviceInfoMessageProtobuf.getDefaultInstance());
        }

        public Builder clearAirPlayGroupID() {
            this.airPlayGroupID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getAirPlayGroupID();
            this.bitField1_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearAirplayReceivers() {
            this.airplayReceivers_ = P.f55801c;
            this.bitField0_ &= Log.LOG_LEVEL_OFF;
            onChanged();
            return this;
        }

        public Builder clearAllClusteredDevices() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.allClusteredDevices_ = Collections.EMPTY_LIST;
            this.bitField1_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearAllowsPairing() {
            this.bitField0_ &= -513;
            this.allowsPairing_ = false;
            onChanged();
            return this;
        }

        public Builder clearApplicationBundleIdentifier() {
            this.applicationBundleIdentifier_ = DeviceInfoMessageProtobuf.getDefaultInstance().getApplicationBundleIdentifier();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearApplicationBundleVersion() {
            this.applicationBundleVersion_ = DeviceInfoMessageProtobuf.getDefaultInstance().getApplicationBundleVersion();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearBluetoothAddress() {
            this.bitField0_ &= -32769;
            this.bluetoothAddress_ = DeviceInfoMessageProtobuf.getDefaultInstance().getBluetoothAddress();
            onChanged();
            return this;
        }

        public Builder clearClusterID() {
            this.clusterID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getClusterID();
            this.bitField1_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearClusterLeaderID() {
            this.clusterLeaderID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getClusterLeaderID();
            this.bitField1_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearClusterType() {
            this.bitField1_ &= -9;
            this.clusterType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearClusteredDevices() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.clusteredDevices_ = Collections.EMPTY_LIST;
            this.bitField1_ &= -1025;
            onChanged();
            return this;
        }

        public Builder clearComputerName() {
            this.computerName_ = DeviceInfoMessageProtobuf.getDefaultInstance().getComputerName();
            this.bitField1_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearConfiguredClusterSize() {
            this.bitField1_ &= -131073;
            this.configuredClusterSize_ = 0;
            onChanged();
            return this;
        }

        public Builder clearConnected() {
            this.bitField0_ &= -1025;
            this.connected_ = false;
            onChanged();
            return this;
        }

        public Builder clearDeviceClass() {
            this.bitField0_ &= -524289;
            this.deviceClass_ = -1;
            onChanged();
            return this;
        }

        public Builder clearDeviceUID() {
            this.deviceUID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getDeviceUID();
            this.bitField0_ &= -131073;
            onChanged();
            return this;
        }

        public Builder clearGroupContainsDiscoverableGroupLeader() {
            this.bitField1_ &= -4097;
            this.groupContainsDiscoverableGroupLeader_ = false;
            onChanged();
            return this;
        }

        public Builder clearGroupName() {
            this.groupName_ = DeviceInfoMessageProtobuf.getDefaultInstance().getGroupName();
            this.bitField0_ &= -33554433;
            onChanged();
            return this;
        }

        public Builder clearGroupUID() {
            this.groupUID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getGroupUID();
            this.bitField0_ &= -16777217;
            onChanged();
            return this;
        }

        public Builder clearGroupedDevices() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.groupedDevices_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -67108865;
            onChanged();
            return this;
        }

        public Builder clearIsAirplayActive() {
            this.bitField0_ &= -268435457;
            this.isAirplayActive_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsClusterAware() {
            this.bitField1_ &= -17;
            this.isClusterAware_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsClusterLeader() {
            this.bitField1_ &= -1048577;
            this.isClusterLeader_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsGroupLeader() {
            this.bitField0_ &= -134217729;
            this.isGroupLeader_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsProxyGroupPlayer() {
            this.bitField0_ &= -4194305;
            this.isProxyGroupPlayer_ = false;
            onChanged();
            return this;
        }

        public Builder clearLastKnownClusterType() {
            this.bitField1_ &= -8193;
            this.lastKnownClusterType_ = 2;
            onChanged();
            return this;
        }

        public Builder clearLastSupportedMessageType() {
            this.bitField0_ &= -129;
            this.lastSupportedMessageType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearLeaderDeviceInfo() {
            this.bitField1_ &= -524289;
            this.leaderDeviceInfo_ = null;
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.leaderDeviceInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLinkAgent() {
            this.linkAgent_ = DeviceInfoMessageProtobuf.getDefaultInstance().getLinkAgent();
            this.bitField1_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearLocalizedModelName() {
            this.localizedModelName_ = DeviceInfoMessageProtobuf.getDefaultInstance().getLocalizedModelName();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearLogicalDeviceCount() {
            this.bitField0_ &= -1048577;
            this.logicalDeviceCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearManagedConfigDeviceID() {
            this.managedConfigDeviceID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getManagedConfigDeviceID();
            this.bitField0_ &= -262145;
            onChanged();
            return this;
        }

        public Builder clearModelID() {
            this.modelID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getModelID();
            this.bitField1_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = DeviceInfoMessageProtobuf.getDefaultInstance().getName();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearParentGroupContainsDiscoverableGroupLeader() {
            this.bitField1_ &= -2049;
            this.parentGroupContainsDiscoverableGroupLeader_ = false;
            onChanged();
            return this;
        }

        public Builder clearPreferredEncoding() {
            this.bitField1_ &= -262145;
            this.preferredEncoding_ = 0;
            onChanged();
            return this;
        }

        public Builder clearProtocolVersion() {
            this.bitField0_ &= -65;
            this.protocolVersion_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearRoutingContextID() {
            this.routingContextID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getRoutingContextID();
            this.bitField1_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearSenderDefaultGroupUID() {
            this.senderDefaultGroupUID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getSenderDefaultGroupUID();
            this.bitField0_ &= -1073741825;
            onChanged();
            return this;
        }

        public Builder clearSharedQueueVersion() {
            this.bitField0_ &= -65537;
            this.sharedQueueVersion_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSupportsACL() {
            this.bitField0_ &= -4097;
            this.supportsACL_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsExtendedMotion() {
            this.bitField0_ &= -16385;
            this.supportsExtendedMotion_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsMultiplayer() {
            this.bitField1_ &= -65;
            this.supportsMultiplayer_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsOutputContextSync() {
            this.bitField1_ &= -32769;
            this.supportsOutputContextSync_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsSharedQueue() {
            this.bitField0_ &= -8193;
            this.supportsSharedQueue_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsSystemPairing() {
            this.bitField0_ &= -257;
            this.supportsSystemPairing_ = false;
            onChanged();
            return this;
        }

        public Builder clearSystemBooksApplication() {
            this.systemBooksApplication_ = DeviceInfoMessageProtobuf.getDefaultInstance().getSystemBooksApplication();
            this.bitField1_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearSystemBuildVersion() {
            this.systemBuildVersion_ = DeviceInfoMessageProtobuf.getDefaultInstance().getSystemBuildVersion();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearSystemMediaApplication() {
            this.systemMediaApplication_ = DeviceInfoMessageProtobuf.getDefaultInstance().getSystemMediaApplication();
            this.bitField0_ &= -2049;
            onChanged();
            return this;
        }

        public Builder clearSystemPodcastApplication() {
            this.systemPodcastApplication_ = DeviceInfoMessageProtobuf.getDefaultInstance().getSystemPodcastApplication();
            this.bitField0_ &= -536870913;
            onChanged();
            return this;
        }

        public Builder clearTightSyncUID() {
            this.tightSyncUID_ = DeviceInfoMessageProtobuf.getDefaultInstance().getTightSyncUID();
            this.bitField0_ &= -8388609;
            onChanged();
            return this;
        }

        public Builder clearTightlySyncedGroup() {
            this.bitField0_ &= -2097153;
            this.tightlySyncedGroup_ = false;
            onChanged();
            return this;
        }

        public Builder clearUniqueIdentifier() {
            this.uniqueIdentifier_ = DeviceInfoMessageProtobuf.getDefaultInstance().getUniqueIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getAirPlayGroupID() {
            Object obj = this.airPlayGroupID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.airPlayGroupID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getAirPlayGroupIDBytes() {
            Object obj = this.airPlayGroupID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.airPlayGroupID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getAirplayReceivers(int i10) {
            return this.airplayReceivers_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getAirplayReceiversBytes(int i10) {
            return this.airplayReceivers_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getAirplayReceiversCount() {
            return this.airplayReceivers_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getAllClusteredDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            return z0Var == null ? this.allClusteredDevices_.get(i10) : (DeviceInfoMessageProtobuf) z0Var.m(i10, false);
        }

        public Builder getAllClusteredDevicesBuilder(int i10) {
            return (Builder) getAllClusteredDevicesFieldBuilder().k(i10);
        }

        public List<Builder> getAllClusteredDevicesBuilderList() {
            return getAllClusteredDevicesFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getAllClusteredDevicesCount() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            return z0Var == null ? this.allClusteredDevices_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<DeviceInfoMessageProtobuf> getAllClusteredDevicesList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.allClusteredDevices_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            return z0Var == null ? this.allClusteredDevices_.get(i10) : (DeviceInfoMessageProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<? extends DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.allClusteredDevices_);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getAllowsPairing() {
            return this.allowsPairing_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getApplicationBundleIdentifier() {
            Object obj = this.applicationBundleIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.applicationBundleIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getApplicationBundleIdentifierBytes() {
            Object obj = this.applicationBundleIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.applicationBundleIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getApplicationBundleVersion() {
            Object obj = this.applicationBundleVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.applicationBundleVersion_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getApplicationBundleVersionBytes() {
            Object obj = this.applicationBundleVersion_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.applicationBundleVersion_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getBluetoothAddress() {
            return this.bluetoothAddress_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getClusterID() {
            Object obj = this.clusterID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.clusterID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getClusterIDBytes() {
            Object obj = this.clusterID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.clusterID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getClusterLeaderID() {
            Object obj = this.clusterLeaderID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.clusterLeaderID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getClusterLeaderIDBytes() {
            Object obj = this.clusterLeaderID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.clusterLeaderID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getClusterType() {
            return this.clusterType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getClusteredDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            return z0Var == null ? this.clusteredDevices_.get(i10) : (DeviceInfoMessageProtobuf) z0Var.m(i10, false);
        }

        public Builder getClusteredDevicesBuilder(int i10) {
            return (Builder) getClusteredDevicesFieldBuilder().k(i10);
        }

        public List<Builder> getClusteredDevicesBuilderList() {
            return getClusteredDevicesFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getClusteredDevicesCount() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            return z0Var == null ? this.clusteredDevices_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<DeviceInfoMessageProtobuf> getClusteredDevicesList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.clusteredDevices_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            return z0Var == null ? this.clusteredDevices_.get(i10) : (DeviceInfoMessageProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<? extends DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.clusteredDevices_);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getComputerName() {
            Object obj = this.computerName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.computerName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getComputerNameBytes() {
            Object obj = this.computerName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.computerName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getConfiguredClusterSize() {
            return this.configuredClusterSize_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getConnected() {
            return this.connected_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceClass getDeviceClass() {
            DeviceClass deviceClassForNumber = DeviceClass.forNumber(this.deviceClass_);
            return deviceClassForNumber == null ? DeviceClass.Invalid : deviceClassForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getDeviceUID() {
            Object obj = this.deviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.deviceUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getDeviceUIDBytes() {
            Object obj = this.deviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.deviceUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getGroupContainsDiscoverableGroupLeader() {
            return this.groupContainsDiscoverableGroupLeader_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getGroupName() {
            Object obj = this.groupName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.groupName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getGroupNameBytes() {
            Object obj = this.groupName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.groupName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getGroupUID() {
            Object obj = this.groupUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.groupUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getGroupUIDBytes() {
            Object obj = this.groupUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.groupUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getGroupedDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            return z0Var == null ? this.groupedDevices_.get(i10) : (DeviceInfoMessageProtobuf) z0Var.m(i10, false);
        }

        public Builder getGroupedDevicesBuilder(int i10) {
            return (Builder) getGroupedDevicesFieldBuilder().k(i10);
        }

        public List<Builder> getGroupedDevicesBuilderList() {
            return getGroupedDevicesFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getGroupedDevicesCount() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            return z0Var == null ? this.groupedDevices_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<DeviceInfoMessageProtobuf> getGroupedDevicesList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.groupedDevices_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            return z0Var == null ? this.groupedDevices_.get(i10) : (DeviceInfoMessageProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public List<? extends DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList() {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.groupedDevices_);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsAirplayActive() {
            return this.isAirplayActive_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsClusterAware() {
            return this.isClusterAware_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsClusterLeader() {
            return this.isClusterLeader_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsGroupLeader() {
            return this.isGroupLeader_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsProxyGroupPlayer() {
            return this.isProxyGroupPlayer_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLastKnownClusterType() {
            return this.lastKnownClusterType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLastSupportedMessageType() {
            return this.lastSupportedMessageType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getLeaderDeviceInfo() {
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobuf) c10.e();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.leaderDeviceInfo_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        public Builder getLeaderDeviceInfoBuilder() {
            this.bitField1_ |= 524288;
            onChanged();
            return (Builder) getLeaderDeviceInfoFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder() {
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobufOrBuilder) c10.f();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.leaderDeviceInfo_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getLinkAgent() {
            Object obj = this.linkAgent_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.linkAgent_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getLinkAgentBytes() {
            Object obj = this.linkAgent_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.linkAgent_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getLocalizedModelName() {
            Object obj = this.localizedModelName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedModelName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getLocalizedModelNameBytes() {
            Object obj = this.localizedModelName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedModelName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLogicalDeviceCount() {
            return this.logicalDeviceCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getManagedConfigDeviceID() {
            Object obj = this.managedConfigDeviceID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.managedConfigDeviceID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getManagedConfigDeviceIDBytes() {
            Object obj = this.managedConfigDeviceID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.managedConfigDeviceID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getModelID() {
            Object obj = this.modelID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.modelID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getModelIDBytes() {
            Object obj = this.modelID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.modelID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.name_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.name_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getParentGroupContainsDiscoverableGroupLeader() {
            return this.parentGroupContainsDiscoverableGroupLeader_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public PreferredEncoding getPreferredEncoding() {
            PreferredEncoding preferredEncodingForNumber = PreferredEncoding.forNumber(this.preferredEncoding_);
            return preferredEncodingForNumber == null ? PreferredEncoding.Default : preferredEncodingForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public long getProtocolVersion() {
            return this.protocolVersion_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getRoutingContextID() {
            Object obj = this.routingContextID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.routingContextID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getRoutingContextIDBytes() {
            Object obj = this.routingContextID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.routingContextID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getSenderDefaultGroupUID() {
            Object obj = this.senderDefaultGroupUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.senderDefaultGroupUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getSenderDefaultGroupUIDBytes() {
            Object obj = this.senderDefaultGroupUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.senderDefaultGroupUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getSharedQueueVersion() {
            return this.sharedQueueVersion_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsACL() {
            return this.supportsACL_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsExtendedMotion() {
            return this.supportsExtendedMotion_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsMultiplayer() {
            return this.supportsMultiplayer_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsOutputContextSync() {
            return this.supportsOutputContextSync_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsSharedQueue() {
            return this.supportsSharedQueue_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsSystemPairing() {
            return this.supportsSystemPairing_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getSystemBooksApplication() {
            Object obj = this.systemBooksApplication_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.systemBooksApplication_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getSystemBooksApplicationBytes() {
            Object obj = this.systemBooksApplication_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.systemBooksApplication_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getSystemBuildVersion() {
            Object obj = this.systemBuildVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.systemBuildVersion_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getSystemBuildVersionBytes() {
            Object obj = this.systemBuildVersion_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.systemBuildVersion_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getSystemMediaApplication() {
            Object obj = this.systemMediaApplication_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.systemMediaApplication_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getSystemMediaApplicationBytes() {
            Object obj = this.systemMediaApplication_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.systemMediaApplication_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getSystemPodcastApplication() {
            Object obj = this.systemPodcastApplication_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.systemPodcastApplication_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getSystemPodcastApplicationBytes() {
            Object obj = this.systemPodcastApplication_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.systemPodcastApplication_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getTightSyncUID() {
            Object obj = this.tightSyncUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.tightSyncUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getTightSyncUIDBytes() {
            Object obj = this.tightSyncUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.tightSyncUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getTightlySyncedGroup() {
            return this.tightlySyncedGroup_;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public String getUniqueIdentifier() {
            Object obj = this.uniqueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.uniqueIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public AbstractC4890h getUniqueIdentifierBytes() {
            Object obj = this.uniqueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.uniqueIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasAirPlayGroupID() {
            return (this.bitField1_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasAllowsPairing() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasApplicationBundleIdentifier() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasApplicationBundleVersion() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasBluetoothAddress() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterID() {
            return (this.bitField1_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterLeaderID() {
            return (this.bitField1_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterType() {
            return (this.bitField1_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasComputerName() {
            return (this.bitField1_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasConfiguredClusterSize() {
            return (this.bitField1_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasConnected() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasDeviceClass() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasDeviceUID() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupContainsDiscoverableGroupLeader() {
            return (this.bitField1_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupName() {
            return (this.bitField0_ & 33554432) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupUID() {
            return (this.bitField0_ & 16777216) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsAirplayActive() {
            return (this.bitField0_ & 268435456) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsClusterAware() {
            return (this.bitField1_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsClusterLeader() {
            return (this.bitField1_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsGroupLeader() {
            return (this.bitField0_ & 134217728) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsProxyGroupPlayer() {
            return (this.bitField0_ & 4194304) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLastKnownClusterType() {
            return (this.bitField1_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLastSupportedMessageType() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLeaderDeviceInfo() {
            return (this.bitField1_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLinkAgent() {
            return (this.bitField1_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLocalizedModelName() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLogicalDeviceCount() {
            return (this.bitField0_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasManagedConfigDeviceID() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasModelID() {
            return (this.bitField1_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasParentGroupContainsDiscoverableGroupLeader() {
            return (this.bitField1_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasPreferredEncoding() {
            return (this.bitField1_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasProtocolVersion() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasRoutingContextID() {
            return (this.bitField1_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSenderDefaultGroupUID() {
            return (this.bitField0_ & C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSharedQueueVersion() {
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsACL() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsExtendedMotion() {
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsMultiplayer() {
            return (this.bitField1_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsOutputContextSync() {
            return (this.bitField1_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsSharedQueue() {
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsSystemPairing() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemBooksApplication() {
            return (this.bitField1_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemBuildVersion() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemMediaApplication() {
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemPodcastApplication() {
            return (this.bitField0_ & 536870912) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasTightSyncUID() {
            return (this.bitField0_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasTightlySyncedGroup() {
            return (this.bitField0_ & 2097152) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable;
            fVar.c(DeviceInfoMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeLeaderDeviceInfo(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf2;
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 != null) {
                c10.g(deviceInfoMessageProtobuf);
            } else if ((this.bitField1_ & 524288) == 0 || (deviceInfoMessageProtobuf2 = this.leaderDeviceInfo_) == null || deviceInfoMessageProtobuf2 == DeviceInfoMessageProtobuf.getDefaultInstance()) {
                this.leaderDeviceInfo_ = deviceInfoMessageProtobuf;
            } else {
                getLeaderDeviceInfoBuilder().mergeFrom(deviceInfoMessageProtobuf);
            }
            this.bitField1_ |= 524288;
            onChanged();
            return this;
        }

        public Builder removeAllClusteredDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureAllClusteredDevicesIsMutable();
            this.allClusteredDevices_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeClusteredDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureClusteredDevicesIsMutable();
            this.clusteredDevices_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeGroupedDevices(int i10) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureGroupedDevicesIsMutable();
            this.groupedDevices_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setAirPlayGroupID(String str) {
            str.getClass();
            this.airPlayGroupID_ = str;
            this.bitField1_ |= 256;
            onChanged();
            return this;
        }

        public Builder setAirPlayGroupIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.airPlayGroupID_ = abstractC4890h;
            this.bitField1_ |= 256;
            onChanged();
            return this;
        }

        public Builder setAirplayReceivers(int i10, String str) {
            str.getClass();
            ensureAirplayReceiversIsMutable();
            this.airplayReceivers_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setAllClusteredDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, deviceInfoMessageProtobuf);
                return this;
            }
            deviceInfoMessageProtobuf.getClass();
            ensureAllClusteredDevicesIsMutable();
            this.allClusteredDevices_.set(i10, deviceInfoMessageProtobuf);
            onChanged();
            return this;
        }

        public Builder setAllowsPairing(boolean z10) {
            this.allowsPairing_ = z10;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setApplicationBundleIdentifier(String str) {
            str.getClass();
            this.applicationBundleIdentifier_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setApplicationBundleIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.applicationBundleIdentifier_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setApplicationBundleVersion(String str) {
            str.getClass();
            this.applicationBundleVersion_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setApplicationBundleVersionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.applicationBundleVersion_ = abstractC4890h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setBluetoothAddress(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.bluetoothAddress_ = abstractC4890h;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setClusterID(String str) {
            str.getClass();
            this.clusterID_ = str;
            this.bitField1_ |= 2;
            onChanged();
            return this;
        }

        public Builder setClusterIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.clusterID_ = abstractC4890h;
            this.bitField1_ |= 2;
            onChanged();
            return this;
        }

        public Builder setClusterLeaderID(String str) {
            str.getClass();
            this.clusterLeaderID_ = str;
            this.bitField1_ |= 4;
            onChanged();
            return this;
        }

        public Builder setClusterLeaderIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.clusterLeaderID_ = abstractC4890h;
            this.bitField1_ |= 4;
            onChanged();
            return this;
        }

        public Builder setClusterType(int i10) {
            this.clusterType_ = i10;
            this.bitField1_ |= 8;
            onChanged();
            return this;
        }

        public Builder setClusteredDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, deviceInfoMessageProtobuf);
                return this;
            }
            deviceInfoMessageProtobuf.getClass();
            ensureClusteredDevicesIsMutable();
            this.clusteredDevices_.set(i10, deviceInfoMessageProtobuf);
            onChanged();
            return this;
        }

        public Builder setComputerName(String str) {
            str.getClass();
            this.computerName_ = str;
            this.bitField1_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setComputerNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.computerName_ = abstractC4890h;
            this.bitField1_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setConfiguredClusterSize(int i10) {
            this.configuredClusterSize_ = i10;
            this.bitField1_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setConnected(boolean z10) {
            this.connected_ = z10;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDeviceClass(DeviceClass deviceClass) {
            deviceClass.getClass();
            this.bitField0_ |= 524288;
            this.deviceClass_ = deviceClass.getNumber();
            onChanged();
            return this;
        }

        public Builder setDeviceUID(String str) {
            str.getClass();
            this.deviceUID_ = str;
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setDeviceUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.deviceUID_ = abstractC4890h;
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setGroupContainsDiscoverableGroupLeader(boolean z10) {
            this.groupContainsDiscoverableGroupLeader_ = z10;
            this.bitField1_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setGroupName(String str) {
            str.getClass();
            this.groupName_ = str;
            this.bitField0_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setGroupNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.groupName_ = abstractC4890h;
            this.bitField0_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setGroupUID(String str) {
            str.getClass();
            this.groupUID_ = str;
            this.bitField0_ |= 16777216;
            onChanged();
            return this;
        }

        public Builder setGroupUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.groupUID_ = abstractC4890h;
            this.bitField0_ |= 16777216;
            onChanged();
            return this;
        }

        public Builder setGroupedDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, deviceInfoMessageProtobuf);
                return this;
            }
            deviceInfoMessageProtobuf.getClass();
            ensureGroupedDevicesIsMutable();
            this.groupedDevices_.set(i10, deviceInfoMessageProtobuf);
            onChanged();
            return this;
        }

        public Builder setIsAirplayActive(boolean z10) {
            this.isAirplayActive_ = z10;
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setIsClusterAware(boolean z10) {
            this.isClusterAware_ = z10;
            this.bitField1_ |= 16;
            onChanged();
            return this;
        }

        public Builder setIsClusterLeader(boolean z10) {
            this.isClusterLeader_ = z10;
            this.bitField1_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setIsGroupLeader(boolean z10) {
            this.isGroupLeader_ = z10;
            this.bitField0_ |= 134217728;
            onChanged();
            return this;
        }

        public Builder setIsProxyGroupPlayer(boolean z10) {
            this.isProxyGroupPlayer_ = z10;
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setLastKnownClusterType(int i10) {
            this.lastKnownClusterType_ = i10;
            this.bitField1_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setLastSupportedMessageType(int i10) {
            this.lastSupportedMessageType_ = i10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setLeaderDeviceInfo(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 == null) {
                deviceInfoMessageProtobuf.getClass();
                this.leaderDeviceInfo_ = deviceInfoMessageProtobuf;
            } else {
                c10.i(deviceInfoMessageProtobuf);
            }
            this.bitField1_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setLinkAgent(String str) {
            str.getClass();
            this.linkAgent_ = str;
            this.bitField1_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLinkAgentBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.linkAgent_ = abstractC4890h;
            this.bitField1_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLocalizedModelName(String str) {
            str.getClass();
            this.localizedModelName_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLocalizedModelNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedModelName_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLogicalDeviceCount(int i10) {
            this.logicalDeviceCount_ = i10;
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setManagedConfigDeviceID(String str) {
            str.getClass();
            this.managedConfigDeviceID_ = str;
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setManagedConfigDeviceIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.managedConfigDeviceID_ = abstractC4890h;
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setModelID(String str) {
            str.getClass();
            this.modelID_ = str;
            this.bitField1_ |= 32;
            onChanged();
            return this;
        }

        public Builder setModelIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.modelID_ = abstractC4890h;
            this.bitField1_ |= 32;
            onChanged();
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.name_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.name_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setParentGroupContainsDiscoverableGroupLeader(boolean z10) {
            this.parentGroupContainsDiscoverableGroupLeader_ = z10;
            this.bitField1_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setPreferredEncoding(PreferredEncoding preferredEncoding) {
            preferredEncoding.getClass();
            this.bitField1_ |= 262144;
            this.preferredEncoding_ = preferredEncoding.getNumber();
            onChanged();
            return this;
        }

        public Builder setProtocolVersion(long j10) {
            this.protocolVersion_ = j10;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setRoutingContextID(String str) {
            str.getClass();
            this.routingContextID_ = str;
            this.bitField1_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRoutingContextIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.routingContextID_ = abstractC4890h;
            this.bitField1_ |= 128;
            onChanged();
            return this;
        }

        public Builder setSenderDefaultGroupUID(String str) {
            str.getClass();
            this.senderDefaultGroupUID_ = str;
            this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setSenderDefaultGroupUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.senderDefaultGroupUID_ = abstractC4890h;
            this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setSharedQueueVersion(int i10) {
            this.sharedQueueVersion_ = i10;
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setSupportsACL(boolean z10) {
            this.supportsACL_ = z10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setSupportsExtendedMotion(boolean z10) {
            this.supportsExtendedMotion_ = z10;
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setSupportsMultiplayer(boolean z10) {
            this.supportsMultiplayer_ = z10;
            this.bitField1_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSupportsOutputContextSync(boolean z10) {
            this.supportsOutputContextSync_ = z10;
            this.bitField1_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setSupportsSharedQueue(boolean z10) {
            this.supportsSharedQueue_ = z10;
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setSupportsSystemPairing(boolean z10) {
            this.supportsSystemPairing_ = z10;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSystemBooksApplication(String str) {
            str.getClass();
            this.systemBooksApplication_ = str;
            this.bitField1_ |= 512;
            onChanged();
            return this;
        }

        public Builder setSystemBooksApplicationBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.systemBooksApplication_ = abstractC4890h;
            this.bitField1_ |= 512;
            onChanged();
            return this;
        }

        public Builder setSystemBuildVersion(String str) {
            str.getClass();
            this.systemBuildVersion_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSystemBuildVersionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.systemBuildVersion_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSystemMediaApplication(String str) {
            str.getClass();
            this.systemMediaApplication_ = str;
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setSystemMediaApplicationBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.systemMediaApplication_ = abstractC4890h;
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setSystemPodcastApplication(String str) {
            str.getClass();
            this.systemPodcastApplication_ = str;
            this.bitField0_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setSystemPodcastApplicationBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.systemPodcastApplication_ = abstractC4890h;
            this.bitField0_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setTightSyncUID(String str) {
            str.getClass();
            this.tightSyncUID_ = str;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setTightSyncUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.tightSyncUID_ = abstractC4890h;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setTightlySyncedGroup(boolean z10) {
            this.tightlySyncedGroup_ = z10;
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setUniqueIdentifier(String str) {
            str.getClass();
            this.uniqueIdentifier_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setUniqueIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.uniqueIdentifier_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public w0 getAirplayReceiversList() {
            return this.airplayReceivers_.o();
        }

        private Builder() {
            this.uniqueIdentifier_ = "";
            this.name_ = "";
            this.localizedModelName_ = "";
            this.systemBuildVersion_ = "";
            this.applicationBundleIdentifier_ = "";
            this.applicationBundleVersion_ = "";
            this.systemMediaApplication_ = "";
            this.bluetoothAddress_ = AbstractC4890h.f55854b;
            this.deviceUID_ = "";
            this.managedConfigDeviceID_ = "";
            this.deviceClass_ = -1;
            this.tightSyncUID_ = "";
            this.groupUID_ = "";
            this.groupName_ = "";
            List<DeviceInfoMessageProtobuf> list = Collections.EMPTY_LIST;
            this.groupedDevices_ = list;
            this.systemPodcastApplication_ = "";
            this.senderDefaultGroupUID_ = "";
            this.airplayReceivers_ = P.f55801c;
            this.linkAgent_ = "";
            this.clusterID_ = "";
            this.clusterLeaderID_ = "";
            this.modelID_ = "";
            this.routingContextID_ = "";
            this.airPlayGroupID_ = "";
            this.systemBooksApplication_ = "";
            this.clusteredDevices_ = list;
            this.lastKnownClusterType_ = 2;
            this.allClusteredDevices_ = list;
            this.computerName_ = "";
            this.preferredEncoding_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public DeviceInfoMessageProtobuf build() {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobufBuildPartial = buildPartial();
            if (deviceInfoMessageProtobufBuildPartial.isInitialized()) {
                return deviceInfoMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) deviceInfoMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public DeviceInfoMessageProtobuf buildPartial() {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = new DeviceInfoMessageProtobuf(this);
            buildPartialRepeatedFields(deviceInfoMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(deviceInfoMessageProtobuf);
            }
            if (this.bitField1_ != 0) {
                buildPartial1(deviceInfoMessageProtobuf);
            }
            onBuilt();
            return deviceInfoMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getDefaultInstanceForType() {
            return DeviceInfoMessageProtobuf.getDefaultInstance();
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

        public Builder addAllClusteredDevicesBuilder(int i10) {
            return (Builder) getAllClusteredDevicesFieldBuilder().c(i10, DeviceInfoMessageProtobuf.getDefaultInstance());
        }

        public Builder addClusteredDevicesBuilder(int i10) {
            return (Builder) getClusteredDevicesFieldBuilder().c(i10, DeviceInfoMessageProtobuf.getDefaultInstance());
        }

        public Builder addGroupedDevicesBuilder(int i10) {
            return (Builder) getGroupedDevicesFieldBuilder().c(i10, DeviceInfoMessageProtobuf.getDefaultInstance());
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
            this.bitField1_ = 0;
            this.uniqueIdentifier_ = "";
            this.name_ = "";
            this.localizedModelName_ = "";
            this.systemBuildVersion_ = "";
            this.applicationBundleIdentifier_ = "";
            this.applicationBundleVersion_ = "";
            this.protocolVersion_ = 0L;
            this.lastSupportedMessageType_ = 0;
            this.supportsSystemPairing_ = false;
            this.allowsPairing_ = false;
            this.connected_ = false;
            this.systemMediaApplication_ = "";
            this.supportsACL_ = false;
            this.supportsSharedQueue_ = false;
            this.supportsExtendedMotion_ = false;
            this.bluetoothAddress_ = AbstractC4890h.f55854b;
            this.sharedQueueVersion_ = 0;
            this.deviceUID_ = "";
            this.managedConfigDeviceID_ = "";
            this.deviceClass_ = -1;
            this.logicalDeviceCount_ = 0;
            this.tightlySyncedGroup_ = false;
            this.isProxyGroupPlayer_ = false;
            this.tightSyncUID_ = "";
            this.groupUID_ = "";
            this.groupName_ = "";
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                this.groupedDevices_ = Collections.EMPTY_LIST;
            } else {
                this.groupedDevices_ = null;
                z0Var.h();
            }
            int i10 = this.bitField0_;
            this.bitField0_ = (-67108865) & i10;
            this.isGroupLeader_ = false;
            this.isAirplayActive_ = false;
            this.systemPodcastApplication_ = "";
            this.senderDefaultGroupUID_ = "";
            this.airplayReceivers_ = P.f55801c;
            this.bitField0_ = i10 & 2080374783;
            this.linkAgent_ = "";
            this.clusterID_ = "";
            this.clusterLeaderID_ = "";
            this.clusterType_ = 0;
            this.isClusterAware_ = false;
            this.modelID_ = "";
            this.supportsMultiplayer_ = false;
            this.routingContextID_ = "";
            this.airPlayGroupID_ = "";
            this.systemBooksApplication_ = "";
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var2 = this.clusteredDevicesBuilder_;
            if (z0Var2 == null) {
                this.clusteredDevices_ = Collections.EMPTY_LIST;
            } else {
                this.clusteredDevices_ = null;
                z0Var2.h();
            }
            this.bitField1_ &= -1025;
            this.parentGroupContainsDiscoverableGroupLeader_ = false;
            this.groupContainsDiscoverableGroupLeader_ = false;
            this.lastKnownClusterType_ = 2;
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var3 = this.allClusteredDevicesBuilder_;
            if (z0Var3 == null) {
                this.allClusteredDevices_ = Collections.EMPTY_LIST;
            } else {
                this.allClusteredDevices_ = null;
                z0Var3.h();
            }
            this.bitField1_ &= -16385;
            this.supportsOutputContextSync_ = false;
            this.computerName_ = "";
            this.configuredClusterSize_ = 0;
            this.preferredEncoding_ = 0;
            this.leaderDeviceInfo_ = null;
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.leaderDeviceInfoBuilder_ = null;
            }
            this.isClusterLeader_ = false;
            return this;
        }

        public Builder addAllClusteredDevices(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var == null) {
                deviceInfoMessageProtobuf.getClass();
                ensureAllClusteredDevicesIsMutable();
                this.allClusteredDevices_.add(deviceInfoMessageProtobuf);
                onChanged();
                return this;
            }
            z0Var.f(deviceInfoMessageProtobuf);
            return this;
        }

        public Builder addClusteredDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var == null) {
                deviceInfoMessageProtobuf.getClass();
                ensureClusteredDevicesIsMutable();
                this.clusteredDevices_.add(i10, deviceInfoMessageProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, deviceInfoMessageProtobuf);
            return this;
        }

        public Builder addGroupedDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                deviceInfoMessageProtobuf.getClass();
                ensureGroupedDevicesIsMutable();
                this.groupedDevices_.add(i10, deviceInfoMessageProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, deviceInfoMessageProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof DeviceInfoMessageProtobuf) {
                return mergeFrom((DeviceInfoMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setAllClusteredDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureAllClusteredDevicesIsMutable();
                this.allClusteredDevices_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setClusteredDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureClusteredDevicesIsMutable();
                this.clusteredDevices_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setGroupedDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                ensureGroupedDevicesIsMutable();
                this.groupedDevices_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setLeaderDeviceInfo(Builder builder) {
            C0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.leaderDeviceInfoBuilder_;
            if (c10 == null) {
                this.leaderDeviceInfo_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField1_ |= 524288;
            onChanged();
            return this;
        }

        public Builder mergeFrom(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            if (deviceInfoMessageProtobuf == DeviceInfoMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (deviceInfoMessageProtobuf.hasUniqueIdentifier()) {
                this.uniqueIdentifier_ = deviceInfoMessageProtobuf.uniqueIdentifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasName()) {
                this.name_ = deviceInfoMessageProtobuf.name_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasLocalizedModelName()) {
                this.localizedModelName_ = deviceInfoMessageProtobuf.localizedModelName_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasSystemBuildVersion()) {
                this.systemBuildVersion_ = deviceInfoMessageProtobuf.systemBuildVersion_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasApplicationBundleIdentifier()) {
                this.applicationBundleIdentifier_ = deviceInfoMessageProtobuf.applicationBundleIdentifier_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasApplicationBundleVersion()) {
                this.applicationBundleVersion_ = deviceInfoMessageProtobuf.applicationBundleVersion_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasProtocolVersion()) {
                setProtocolVersion(deviceInfoMessageProtobuf.getProtocolVersion());
            }
            if (deviceInfoMessageProtobuf.hasLastSupportedMessageType()) {
                setLastSupportedMessageType(deviceInfoMessageProtobuf.getLastSupportedMessageType());
            }
            if (deviceInfoMessageProtobuf.hasSupportsSystemPairing()) {
                setSupportsSystemPairing(deviceInfoMessageProtobuf.getSupportsSystemPairing());
            }
            if (deviceInfoMessageProtobuf.hasAllowsPairing()) {
                setAllowsPairing(deviceInfoMessageProtobuf.getAllowsPairing());
            }
            if (deviceInfoMessageProtobuf.hasConnected()) {
                setConnected(deviceInfoMessageProtobuf.getConnected());
            }
            if (deviceInfoMessageProtobuf.hasSystemMediaApplication()) {
                this.systemMediaApplication_ = deviceInfoMessageProtobuf.systemMediaApplication_;
                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasSupportsACL()) {
                setSupportsACL(deviceInfoMessageProtobuf.getSupportsACL());
            }
            if (deviceInfoMessageProtobuf.hasSupportsSharedQueue()) {
                setSupportsSharedQueue(deviceInfoMessageProtobuf.getSupportsSharedQueue());
            }
            if (deviceInfoMessageProtobuf.hasSupportsExtendedMotion()) {
                setSupportsExtendedMotion(deviceInfoMessageProtobuf.getSupportsExtendedMotion());
            }
            if (deviceInfoMessageProtobuf.hasBluetoothAddress()) {
                setBluetoothAddress(deviceInfoMessageProtobuf.getBluetoothAddress());
            }
            if (deviceInfoMessageProtobuf.hasSharedQueueVersion()) {
                setSharedQueueVersion(deviceInfoMessageProtobuf.getSharedQueueVersion());
            }
            if (deviceInfoMessageProtobuf.hasDeviceUID()) {
                this.deviceUID_ = deviceInfoMessageProtobuf.deviceUID_;
                this.bitField0_ |= 131072;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasManagedConfigDeviceID()) {
                this.managedConfigDeviceID_ = deviceInfoMessageProtobuf.managedConfigDeviceID_;
                this.bitField0_ |= 262144;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasDeviceClass()) {
                setDeviceClass(deviceInfoMessageProtobuf.getDeviceClass());
            }
            if (deviceInfoMessageProtobuf.hasLogicalDeviceCount()) {
                setLogicalDeviceCount(deviceInfoMessageProtobuf.getLogicalDeviceCount());
            }
            if (deviceInfoMessageProtobuf.hasTightlySyncedGroup()) {
                setTightlySyncedGroup(deviceInfoMessageProtobuf.getTightlySyncedGroup());
            }
            if (deviceInfoMessageProtobuf.hasIsProxyGroupPlayer()) {
                setIsProxyGroupPlayer(deviceInfoMessageProtobuf.getIsProxyGroupPlayer());
            }
            if (deviceInfoMessageProtobuf.hasTightSyncUID()) {
                this.tightSyncUID_ = deviceInfoMessageProtobuf.tightSyncUID_;
                this.bitField0_ |= 8388608;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasGroupUID()) {
                this.groupUID_ = deviceInfoMessageProtobuf.groupUID_;
                this.bitField0_ |= 16777216;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasGroupName()) {
                this.groupName_ = deviceInfoMessageProtobuf.groupName_;
                this.bitField0_ |= 33554432;
                onChanged();
            }
            if (this.groupedDevicesBuilder_ == null) {
                if (!deviceInfoMessageProtobuf.groupedDevices_.isEmpty()) {
                    if (this.groupedDevices_.isEmpty()) {
                        this.groupedDevices_ = deviceInfoMessageProtobuf.groupedDevices_;
                        this.bitField0_ &= -67108865;
                    } else {
                        ensureGroupedDevicesIsMutable();
                        this.groupedDevices_.addAll(deviceInfoMessageProtobuf.groupedDevices_);
                    }
                    onChanged();
                }
            } else if (!deviceInfoMessageProtobuf.groupedDevices_.isEmpty()) {
                if (!this.groupedDevicesBuilder_.f56488b.isEmpty()) {
                    this.groupedDevicesBuilder_.b(deviceInfoMessageProtobuf.groupedDevices_);
                } else {
                    this.groupedDevicesBuilder_.f56487a = null;
                    this.groupedDevicesBuilder_ = null;
                    this.groupedDevices_ = deviceInfoMessageProtobuf.groupedDevices_;
                    this.bitField0_ &= -67108865;
                    this.groupedDevicesBuilder_ = I.alwaysUseFieldBuilders ? getGroupedDevicesFieldBuilder() : null;
                }
            }
            if (deviceInfoMessageProtobuf.hasIsGroupLeader()) {
                setIsGroupLeader(deviceInfoMessageProtobuf.getIsGroupLeader());
            }
            if (deviceInfoMessageProtobuf.hasIsAirplayActive()) {
                setIsAirplayActive(deviceInfoMessageProtobuf.getIsAirplayActive());
            }
            if (deviceInfoMessageProtobuf.hasSystemPodcastApplication()) {
                this.systemPodcastApplication_ = deviceInfoMessageProtobuf.systemPodcastApplication_;
                this.bitField0_ |= 536870912;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasSenderDefaultGroupUID()) {
                this.senderDefaultGroupUID_ = deviceInfoMessageProtobuf.senderDefaultGroupUID_;
                this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
                onChanged();
            }
            if (!deviceInfoMessageProtobuf.airplayReceivers_.isEmpty()) {
                if (this.airplayReceivers_.isEmpty()) {
                    this.airplayReceivers_ = deviceInfoMessageProtobuf.airplayReceivers_;
                    this.bitField0_ &= Log.LOG_LEVEL_OFF;
                } else {
                    ensureAirplayReceiversIsMutable();
                    this.airplayReceivers_.addAll(deviceInfoMessageProtobuf.airplayReceivers_);
                }
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasLinkAgent()) {
                this.linkAgent_ = deviceInfoMessageProtobuf.linkAgent_;
                this.bitField1_ |= 1;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasClusterID()) {
                this.clusterID_ = deviceInfoMessageProtobuf.clusterID_;
                this.bitField1_ |= 2;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasClusterLeaderID()) {
                this.clusterLeaderID_ = deviceInfoMessageProtobuf.clusterLeaderID_;
                this.bitField1_ |= 4;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasClusterType()) {
                setClusterType(deviceInfoMessageProtobuf.getClusterType());
            }
            if (deviceInfoMessageProtobuf.hasIsClusterAware()) {
                setIsClusterAware(deviceInfoMessageProtobuf.getIsClusterAware());
            }
            if (deviceInfoMessageProtobuf.hasModelID()) {
                this.modelID_ = deviceInfoMessageProtobuf.modelID_;
                this.bitField1_ |= 32;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasSupportsMultiplayer()) {
                setSupportsMultiplayer(deviceInfoMessageProtobuf.getSupportsMultiplayer());
            }
            if (deviceInfoMessageProtobuf.hasRoutingContextID()) {
                this.routingContextID_ = deviceInfoMessageProtobuf.routingContextID_;
                this.bitField1_ |= 128;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasAirPlayGroupID()) {
                this.airPlayGroupID_ = deviceInfoMessageProtobuf.airPlayGroupID_;
                this.bitField1_ |= 256;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasSystemBooksApplication()) {
                this.systemBooksApplication_ = deviceInfoMessageProtobuf.systemBooksApplication_;
                this.bitField1_ |= 512;
                onChanged();
            }
            if (this.clusteredDevicesBuilder_ == null) {
                if (!deviceInfoMessageProtobuf.clusteredDevices_.isEmpty()) {
                    if (this.clusteredDevices_.isEmpty()) {
                        this.clusteredDevices_ = deviceInfoMessageProtobuf.clusteredDevices_;
                        this.bitField1_ &= -1025;
                    } else {
                        ensureClusteredDevicesIsMutable();
                        this.clusteredDevices_.addAll(deviceInfoMessageProtobuf.clusteredDevices_);
                    }
                    onChanged();
                }
            } else if (!deviceInfoMessageProtobuf.clusteredDevices_.isEmpty()) {
                if (!this.clusteredDevicesBuilder_.f56488b.isEmpty()) {
                    this.clusteredDevicesBuilder_.b(deviceInfoMessageProtobuf.clusteredDevices_);
                } else {
                    this.clusteredDevicesBuilder_.f56487a = null;
                    this.clusteredDevicesBuilder_ = null;
                    this.clusteredDevices_ = deviceInfoMessageProtobuf.clusteredDevices_;
                    this.bitField1_ &= -1025;
                    this.clusteredDevicesBuilder_ = I.alwaysUseFieldBuilders ? getClusteredDevicesFieldBuilder() : null;
                }
            }
            if (deviceInfoMessageProtobuf.hasParentGroupContainsDiscoverableGroupLeader()) {
                setParentGroupContainsDiscoverableGroupLeader(deviceInfoMessageProtobuf.getParentGroupContainsDiscoverableGroupLeader());
            }
            if (deviceInfoMessageProtobuf.hasGroupContainsDiscoverableGroupLeader()) {
                setGroupContainsDiscoverableGroupLeader(deviceInfoMessageProtobuf.getGroupContainsDiscoverableGroupLeader());
            }
            if (deviceInfoMessageProtobuf.hasLastKnownClusterType()) {
                setLastKnownClusterType(deviceInfoMessageProtobuf.getLastKnownClusterType());
            }
            if (this.allClusteredDevicesBuilder_ == null) {
                if (!deviceInfoMessageProtobuf.allClusteredDevices_.isEmpty()) {
                    if (this.allClusteredDevices_.isEmpty()) {
                        this.allClusteredDevices_ = deviceInfoMessageProtobuf.allClusteredDevices_;
                        this.bitField1_ &= -16385;
                    } else {
                        ensureAllClusteredDevicesIsMutable();
                        this.allClusteredDevices_.addAll(deviceInfoMessageProtobuf.allClusteredDevices_);
                    }
                    onChanged();
                }
            } else if (!deviceInfoMessageProtobuf.allClusteredDevices_.isEmpty()) {
                if (!this.allClusteredDevicesBuilder_.f56488b.isEmpty()) {
                    this.allClusteredDevicesBuilder_.b(deviceInfoMessageProtobuf.allClusteredDevices_);
                } else {
                    this.allClusteredDevicesBuilder_.f56487a = null;
                    this.allClusteredDevicesBuilder_ = null;
                    this.allClusteredDevices_ = deviceInfoMessageProtobuf.allClusteredDevices_;
                    this.bitField1_ &= -16385;
                    this.allClusteredDevicesBuilder_ = I.alwaysUseFieldBuilders ? getAllClusteredDevicesFieldBuilder() : null;
                }
            }
            if (deviceInfoMessageProtobuf.hasSupportsOutputContextSync()) {
                setSupportsOutputContextSync(deviceInfoMessageProtobuf.getSupportsOutputContextSync());
            }
            if (deviceInfoMessageProtobuf.hasComputerName()) {
                this.computerName_ = deviceInfoMessageProtobuf.computerName_;
                this.bitField1_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                onChanged();
            }
            if (deviceInfoMessageProtobuf.hasConfiguredClusterSize()) {
                setConfiguredClusterSize(deviceInfoMessageProtobuf.getConfiguredClusterSize());
            }
            if (deviceInfoMessageProtobuf.hasPreferredEncoding()) {
                setPreferredEncoding(deviceInfoMessageProtobuf.getPreferredEncoding());
            }
            if (deviceInfoMessageProtobuf.hasLeaderDeviceInfo()) {
                mergeLeaderDeviceInfo(deviceInfoMessageProtobuf.getLeaderDeviceInfo());
            }
            if (deviceInfoMessageProtobuf.hasIsClusterLeader()) {
                setIsClusterLeader(deviceInfoMessageProtobuf.getIsClusterLeader());
            }
            mo30mergeUnknownFields(deviceInfoMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAllClusteredDevices(int i10, DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var == null) {
                deviceInfoMessageProtobuf.getClass();
                ensureAllClusteredDevicesIsMutable();
                this.allClusteredDevices_.add(i10, deviceInfoMessageProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, deviceInfoMessageProtobuf);
            return this;
        }

        public Builder addClusteredDevices(Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureClusteredDevicesIsMutable();
                this.clusteredDevices_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addGroupedDevices(Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                ensureGroupedDevicesIsMutable();
                this.groupedDevices_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addAllClusteredDevices(Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureAllClusteredDevicesIsMutable();
                this.allClusteredDevices_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addClusteredDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.clusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureClusteredDevicesIsMutable();
                this.clusteredDevices_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addGroupedDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
            if (z0Var == null) {
                ensureGroupedDevicesIsMutable();
                this.groupedDevices_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addAllClusteredDevices(int i10, Builder builder) {
            z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.allClusteredDevicesBuilder_;
            if (z0Var == null) {
                ensureAllClusteredDevicesIsMutable();
                this.allClusteredDevices_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.uniqueIdentifier_ = "";
            this.name_ = "";
            this.localizedModelName_ = "";
            this.systemBuildVersion_ = "";
            this.applicationBundleIdentifier_ = "";
            this.applicationBundleVersion_ = "";
            this.systemMediaApplication_ = "";
            this.bluetoothAddress_ = AbstractC4890h.f55854b;
            this.deviceUID_ = "";
            this.managedConfigDeviceID_ = "";
            this.deviceClass_ = -1;
            this.tightSyncUID_ = "";
            this.groupUID_ = "";
            this.groupName_ = "";
            List<DeviceInfoMessageProtobuf> list = Collections.EMPTY_LIST;
            this.groupedDevices_ = list;
            this.systemPodcastApplication_ = "";
            this.senderDefaultGroupUID_ = "";
            this.airplayReceivers_ = P.f55801c;
            this.linkAgent_ = "";
            this.clusterID_ = "";
            this.clusterLeaderID_ = "";
            this.modelID_ = "";
            this.routingContextID_ = "";
            this.airPlayGroupID_ = "";
            this.systemBooksApplication_ = "";
            this.clusteredDevices_ = list;
            this.lastKnownClusterType_ = 2;
            this.allClusteredDevices_ = list;
            this.computerName_ = "";
            this.preferredEncoding_ = 0;
            maybeForceBuilderInitialization();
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
                            case 10:
                                this.uniqueIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.name_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.localizedModelName_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.systemBuildVersion_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                this.applicationBundleIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                                continue;
                            case 50:
                                this.applicationBundleVersion_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
                                continue;
                            case 56:
                                this.protocolVersion_ = abstractC4892i.H();
                                this.bitField0_ |= 64;
                                continue;
                            case 64:
                                this.lastSupportedMessageType_ = abstractC4892i.G();
                                this.bitField0_ |= 128;
                                continue;
                            case 72:
                                this.supportsSystemPairing_ = abstractC4892i.l();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                this.allowsPairing_ = abstractC4892i.l();
                                this.bitField0_ |= 512;
                                continue;
                            case 88:
                                this.connected_ = abstractC4892i.l();
                                this.bitField0_ |= 1024;
                                continue;
                            case 98:
                                this.systemMediaApplication_ = abstractC4892i.m();
                                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.supportsACL_ = abstractC4892i.l();
                                this.bitField0_ |= 4096;
                                continue;
                            case 112:
                                this.supportsSharedQueue_ = abstractC4892i.l();
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 120:
                                this.supportsExtendedMotion_ = abstractC4892i.l();
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                this.bluetoothAddress_ = abstractC4892i.m();
                                this.bitField0_ |= 32768;
                                continue;
                            case BR.explanation /* 136 */:
                                this.sharedQueueVersion_ = abstractC4892i.G();
                                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case BR.hasArtistLink /* 154 */:
                                this.deviceUID_ = abstractC4892i.m();
                                this.bitField0_ |= 131072;
                                continue;
                            case BR.heroArtwork /* 162 */:
                                this.managedConfigDeviceID_ = abstractC4892i.m();
                                this.bitField0_ |= 262144;
                                continue;
                            case BR.hideDescription /* 168 */:
                                int iO = abstractC4892i.o();
                                if (DeviceClass.forNumber(iO) == null) {
                                    mergeUnknownVarintField(21, iO);
                                } else {
                                    this.deviceClass_ = iO;
                                    this.bitField0_ |= 524288;
                                    continue;
                                }
                                break;
                            case BR.hideTitle /* 176 */:
                                this.logicalDeviceCount_ = abstractC4892i.G();
                                this.bitField0_ |= 1048576;
                                continue;
                            case BR.icon /* 184 */:
                                this.tightlySyncedGroup_ = abstractC4892i.l();
                                this.bitField0_ |= 2097152;
                                continue;
                            case 192:
                                this.isProxyGroupPlayer_ = abstractC4892i.l();
                                this.bitField0_ |= 4194304;
                                continue;
                            case BR.isActionDisabled /* 202 */:
                                this.tightSyncUID_ = abstractC4892i.m();
                                this.bitField0_ |= 8388608;
                                continue;
                            case BR.isCollaborative /* 210 */:
                                this.groupUID_ = abstractC4892i.m();
                                this.bitField0_ |= 16777216;
                                continue;
                            case BR.isDownloading /* 218 */:
                                this.groupName_ = abstractC4892i.m();
                                this.bitField0_ |= 33554432;
                                continue;
                            case BR.isFloatingSearchBarHidden /* 226 */:
                                DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = (DeviceInfoMessageProtobuf) abstractC4892i.v(DeviceInfoMessageProtobuf.PARSER, c4919x);
                                z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var = this.groupedDevicesBuilder_;
                                if (z0Var == null) {
                                    ensureGroupedDevicesIsMutable();
                                    this.groupedDevices_.add(deviceInfoMessageProtobuf);
                                } else {
                                    z0Var.f(deviceInfoMessageProtobuf);
                                    continue;
                                }
                                break;
                            case BR.isInitialized /* 232 */:
                                this.isGroupLeader_ = abstractC4892i.l();
                                this.bitField0_ |= 134217728;
                                continue;
                            case 240:
                                this.isAirplayActive_ = abstractC4892i.l();
                                this.bitField0_ |= 268435456;
                                continue;
                            case BR.isSeeAllInvisible /* 250 */:
                                this.systemPodcastApplication_ = abstractC4892i.m();
                                this.bitField0_ |= 536870912;
                                continue;
                            case BR.isTableTopPosture /* 258 */:
                                this.senderDefaultGroupUID_ = abstractC4892i.m();
                                this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case BR.label /* 266 */:
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureAirplayReceiversIsMutable();
                                this.airplayReceivers_.G(c0647hM);
                                continue;
                            case BR.lines /* 274 */:
                                this.linkAgent_ = abstractC4892i.m();
                                this.bitField1_ |= 1;
                                continue;
                            case BR.maskCornerRadiusBottom /* 282 */:
                                this.clusterID_ = abstractC4892i.m();
                                this.bitField1_ |= 2;
                                continue;
                            case BR.menuItem /* 290 */:
                                this.clusterLeaderID_ = abstractC4892i.m();
                                this.bitField1_ |= 4;
                                continue;
                            case BR.monthTextColor /* 296 */:
                                this.clusterType_ = abstractC4892i.G();
                                this.bitField1_ |= 8;
                                continue;
                            case BR.normalScale /* 304 */:
                                this.isClusterAware_ = abstractC4892i.l();
                                this.bitField1_ |= 16;
                                continue;
                            case BR.outlineResource /* 314 */:
                                this.modelID_ = abstractC4892i.m();
                                this.bitField1_ |= 32;
                                continue;
                            case 320:
                                this.supportsMultiplayer_ = abstractC4892i.l();
                                this.bitField1_ |= 64;
                                continue;
                            case 330:
                                this.routingContextID_ = abstractC4892i.m();
                                this.bitField1_ |= 128;
                                continue;
                            case 338:
                                this.airPlayGroupID_ = abstractC4892i.m();
                                this.bitField1_ |= 256;
                                continue;
                            case BR.querySummarizationLink /* 346 */:
                                this.systemBooksApplication_ = abstractC4892i.m();
                                this.bitField1_ |= 512;
                                continue;
                            case 354:
                                DeviceInfoMessageProtobuf deviceInfoMessageProtobuf2 = (DeviceInfoMessageProtobuf) abstractC4892i.v(DeviceInfoMessageProtobuf.PARSER, c4919x);
                                z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var2 = this.clusteredDevicesBuilder_;
                                if (z0Var2 == null) {
                                    ensureClusteredDevicesIsMutable();
                                    this.clusteredDevices_.add(deviceInfoMessageProtobuf2);
                                } else {
                                    z0Var2.f(deviceInfoMessageProtobuf2);
                                    continue;
                                }
                                break;
                            case BR.repeatActionAllowed /* 360 */:
                                this.parentGroupContainsDiscoverableGroupLeader_ = abstractC4892i.l();
                                this.bitField1_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 368:
                                this.groupContainsDiscoverableGroupLeader_ = abstractC4892i.l();
                                this.bitField1_ |= 4096;
                                continue;
                            case BR.seeking /* 376 */:
                                this.lastKnownClusterType_ = abstractC4892i.G();
                                this.bitField1_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 386:
                                DeviceInfoMessageProtobuf deviceInfoMessageProtobuf3 = (DeviceInfoMessageProtobuf) abstractC4892i.v(DeviceInfoMessageProtobuf.PARSER, c4919x);
                                z0<DeviceInfoMessageProtobuf, Builder, DeviceInfoMessageProtobufOrBuilder> z0Var3 = this.allClusteredDevicesBuilder_;
                                if (z0Var3 == null) {
                                    ensureAllClusteredDevicesIsMutable();
                                    this.allClusteredDevices_.add(deviceInfoMessageProtobuf3);
                                } else {
                                    z0Var3.f(deviceInfoMessageProtobuf3);
                                    continue;
                                }
                                break;
                            case BR.showProviderVisibility /* 392 */:
                                this.supportsOutputContextSync_ = abstractC4892i.l();
                                this.bitField1_ |= 32768;
                                continue;
                            case 402:
                                this.computerName_ = abstractC4892i.m();
                                this.bitField1_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case BR.sortOrdering /* 408 */:
                                this.configuredClusterSize_ = abstractC4892i.G();
                                this.bitField1_ |= 131072;
                                continue;
                            case BR.stationSubTitle /* 416 */:
                                int iO2 = abstractC4892i.o();
                                if (PreferredEncoding.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(52, iO2);
                                } else {
                                    this.preferredEncoding_ = iO2;
                                    this.bitField1_ |= 262144;
                                    continue;
                                }
                                break;
                            case BR.thumbnailImageUrl /* 434 */:
                                abstractC4892i.w(getLeaderDeviceInfoFieldBuilder().d(), c4919x);
                                this.bitField1_ |= 524288;
                                continue;
                            case BR.timeCaption /* 440 */:
                                this.isClusterLeader_ = abstractC4892i.l();
                                this.bitField1_ |= 1048576;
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
    public enum DeviceClass implements K.c {
        Invalid(-1),
        iPhone(1),
        iPod(2),
        iPad(3),
        AppleTV(4),
        iFPGA(5),
        Watch(6),
        Accessory(7),
        Bridge(8),
        Mac(9);

        public static final int Accessory_VALUE = 7;
        public static final int AppleTV_VALUE = 4;
        public static final int Bridge_VALUE = 8;
        public static final int Invalid_VALUE = -1;
        public static final int Mac_VALUE = 9;
        public static final int Watch_VALUE = 6;
        public static final int iFPGA_VALUE = 5;
        public static final int iPad_VALUE = 3;
        public static final int iPhone_VALUE = 1;
        public static final int iPod_VALUE = 2;
        private final int value;
        private static final K.d<DeviceClass> internalValueMap = new K.d<DeviceClass>() { // from class: com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DeviceClass m63findValueByNumber(int i10) {
                return DeviceClass.forNumber(i10);
            }
        };
        private static final DeviceClass[] VALUES = values();

        DeviceClass(int i10) {
            this.value = i10;
        }

        public static DeviceClass forNumber(int i10) {
            switch (i10) {
                case -1:
                    return Invalid;
                case 0:
                default:
                    return null;
                case 1:
                    return iPhone;
                case 2:
                    return iPod;
                case 3:
                    return iPad;
                case 4:
                    return AppleTV;
                case 5:
                    return iFPGA;
                case 6:
                    return Watch;
                case 7:
                    return Accessory;
                case 8:
                    return Bridge;
                case 9:
                    return Mac;
            }
        }

        public static final C4908q.e getDescriptor() {
            return DeviceInfoMessageProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<DeviceClass> internalGetValueMap() {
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
        public static DeviceClass valueOf(int i10) {
            return forNumber(i10);
        }

        public static DeviceClass valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PreferredEncoding implements K.c {
        Default(0),
        JSON(1);

        public static final int Default_VALUE = 0;
        public static final int JSON_VALUE = 1;
        private final int value;
        private static final K.d<PreferredEncoding> internalValueMap = new K.d<PreferredEncoding>() { // from class: com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public PreferredEncoding m64findValueByNumber(int i10) {
                return PreferredEncoding.forNumber(i10);
            }
        };
        private static final PreferredEncoding[] VALUES = values();

        PreferredEncoding(int i10) {
            this.value = i10;
        }

        public static PreferredEncoding forNumber(int i10) {
            if (i10 == 0) {
                return Default;
            }
            if (i10 != 1) {
                return null;
            }
            return JSON;
        }

        public static final C4908q.e getDescriptor() {
            return DeviceInfoMessageProtobuf.getDescriptor().r().get(1);
        }

        public static K.d<PreferredEncoding> internalGetValueMap() {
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
        public static PreferredEncoding valueOf(int i10) {
            return forNumber(i10);
        }

        public static PreferredEncoding valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ DeviceInfoMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static DeviceInfoMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeviceInfoMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DeviceInfoMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<DeviceInfoMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeviceInfoMessageProtobuf)) {
            return super.equals(obj);
        }
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = (DeviceInfoMessageProtobuf) obj;
        if (hasUniqueIdentifier() != deviceInfoMessageProtobuf.hasUniqueIdentifier()) {
            return false;
        }
        if ((hasUniqueIdentifier() && !getUniqueIdentifier().equals(deviceInfoMessageProtobuf.getUniqueIdentifier())) || hasName() != deviceInfoMessageProtobuf.hasName()) {
            return false;
        }
        if ((hasName() && !getName().equals(deviceInfoMessageProtobuf.getName())) || hasLocalizedModelName() != deviceInfoMessageProtobuf.hasLocalizedModelName()) {
            return false;
        }
        if ((hasLocalizedModelName() && !getLocalizedModelName().equals(deviceInfoMessageProtobuf.getLocalizedModelName())) || hasSystemBuildVersion() != deviceInfoMessageProtobuf.hasSystemBuildVersion()) {
            return false;
        }
        if ((hasSystemBuildVersion() && !getSystemBuildVersion().equals(deviceInfoMessageProtobuf.getSystemBuildVersion())) || hasApplicationBundleIdentifier() != deviceInfoMessageProtobuf.hasApplicationBundleIdentifier()) {
            return false;
        }
        if ((hasApplicationBundleIdentifier() && !getApplicationBundleIdentifier().equals(deviceInfoMessageProtobuf.getApplicationBundleIdentifier())) || hasApplicationBundleVersion() != deviceInfoMessageProtobuf.hasApplicationBundleVersion()) {
            return false;
        }
        if ((hasApplicationBundleVersion() && !getApplicationBundleVersion().equals(deviceInfoMessageProtobuf.getApplicationBundleVersion())) || hasProtocolVersion() != deviceInfoMessageProtobuf.hasProtocolVersion()) {
            return false;
        }
        if ((hasProtocolVersion() && getProtocolVersion() != deviceInfoMessageProtobuf.getProtocolVersion()) || hasLastSupportedMessageType() != deviceInfoMessageProtobuf.hasLastSupportedMessageType()) {
            return false;
        }
        if ((hasLastSupportedMessageType() && getLastSupportedMessageType() != deviceInfoMessageProtobuf.getLastSupportedMessageType()) || hasSupportsSystemPairing() != deviceInfoMessageProtobuf.hasSupportsSystemPairing()) {
            return false;
        }
        if ((hasSupportsSystemPairing() && getSupportsSystemPairing() != deviceInfoMessageProtobuf.getSupportsSystemPairing()) || hasAllowsPairing() != deviceInfoMessageProtobuf.hasAllowsPairing()) {
            return false;
        }
        if ((hasAllowsPairing() && getAllowsPairing() != deviceInfoMessageProtobuf.getAllowsPairing()) || hasConnected() != deviceInfoMessageProtobuf.hasConnected()) {
            return false;
        }
        if ((hasConnected() && getConnected() != deviceInfoMessageProtobuf.getConnected()) || hasSystemMediaApplication() != deviceInfoMessageProtobuf.hasSystemMediaApplication()) {
            return false;
        }
        if ((hasSystemMediaApplication() && !getSystemMediaApplication().equals(deviceInfoMessageProtobuf.getSystemMediaApplication())) || hasSupportsACL() != deviceInfoMessageProtobuf.hasSupportsACL()) {
            return false;
        }
        if ((hasSupportsACL() && getSupportsACL() != deviceInfoMessageProtobuf.getSupportsACL()) || hasSupportsSharedQueue() != deviceInfoMessageProtobuf.hasSupportsSharedQueue()) {
            return false;
        }
        if ((hasSupportsSharedQueue() && getSupportsSharedQueue() != deviceInfoMessageProtobuf.getSupportsSharedQueue()) || hasSupportsExtendedMotion() != deviceInfoMessageProtobuf.hasSupportsExtendedMotion()) {
            return false;
        }
        if ((hasSupportsExtendedMotion() && getSupportsExtendedMotion() != deviceInfoMessageProtobuf.getSupportsExtendedMotion()) || hasBluetoothAddress() != deviceInfoMessageProtobuf.hasBluetoothAddress()) {
            return false;
        }
        if ((hasBluetoothAddress() && !getBluetoothAddress().equals(deviceInfoMessageProtobuf.getBluetoothAddress())) || hasSharedQueueVersion() != deviceInfoMessageProtobuf.hasSharedQueueVersion()) {
            return false;
        }
        if ((hasSharedQueueVersion() && getSharedQueueVersion() != deviceInfoMessageProtobuf.getSharedQueueVersion()) || hasDeviceUID() != deviceInfoMessageProtobuf.hasDeviceUID()) {
            return false;
        }
        if ((hasDeviceUID() && !getDeviceUID().equals(deviceInfoMessageProtobuf.getDeviceUID())) || hasManagedConfigDeviceID() != deviceInfoMessageProtobuf.hasManagedConfigDeviceID()) {
            return false;
        }
        if ((hasManagedConfigDeviceID() && !getManagedConfigDeviceID().equals(deviceInfoMessageProtobuf.getManagedConfigDeviceID())) || hasDeviceClass() != deviceInfoMessageProtobuf.hasDeviceClass()) {
            return false;
        }
        if ((hasDeviceClass() && this.deviceClass_ != deviceInfoMessageProtobuf.deviceClass_) || hasLogicalDeviceCount() != deviceInfoMessageProtobuf.hasLogicalDeviceCount()) {
            return false;
        }
        if ((hasLogicalDeviceCount() && getLogicalDeviceCount() != deviceInfoMessageProtobuf.getLogicalDeviceCount()) || hasTightlySyncedGroup() != deviceInfoMessageProtobuf.hasTightlySyncedGroup()) {
            return false;
        }
        if ((hasTightlySyncedGroup() && getTightlySyncedGroup() != deviceInfoMessageProtobuf.getTightlySyncedGroup()) || hasIsProxyGroupPlayer() != deviceInfoMessageProtobuf.hasIsProxyGroupPlayer()) {
            return false;
        }
        if ((hasIsProxyGroupPlayer() && getIsProxyGroupPlayer() != deviceInfoMessageProtobuf.getIsProxyGroupPlayer()) || hasTightSyncUID() != deviceInfoMessageProtobuf.hasTightSyncUID()) {
            return false;
        }
        if ((hasTightSyncUID() && !getTightSyncUID().equals(deviceInfoMessageProtobuf.getTightSyncUID())) || hasGroupUID() != deviceInfoMessageProtobuf.hasGroupUID()) {
            return false;
        }
        if ((hasGroupUID() && !getGroupUID().equals(deviceInfoMessageProtobuf.getGroupUID())) || hasGroupName() != deviceInfoMessageProtobuf.hasGroupName()) {
            return false;
        }
        if ((hasGroupName() && !getGroupName().equals(deviceInfoMessageProtobuf.getGroupName())) || !getGroupedDevicesList().equals(deviceInfoMessageProtobuf.getGroupedDevicesList()) || hasIsGroupLeader() != deviceInfoMessageProtobuf.hasIsGroupLeader()) {
            return false;
        }
        if ((hasIsGroupLeader() && getIsGroupLeader() != deviceInfoMessageProtobuf.getIsGroupLeader()) || hasIsAirplayActive() != deviceInfoMessageProtobuf.hasIsAirplayActive()) {
            return false;
        }
        if ((hasIsAirplayActive() && getIsAirplayActive() != deviceInfoMessageProtobuf.getIsAirplayActive()) || hasSystemPodcastApplication() != deviceInfoMessageProtobuf.hasSystemPodcastApplication()) {
            return false;
        }
        if ((hasSystemPodcastApplication() && !getSystemPodcastApplication().equals(deviceInfoMessageProtobuf.getSystemPodcastApplication())) || hasSenderDefaultGroupUID() != deviceInfoMessageProtobuf.hasSenderDefaultGroupUID()) {
            return false;
        }
        if ((hasSenderDefaultGroupUID() && !getSenderDefaultGroupUID().equals(deviceInfoMessageProtobuf.getSenderDefaultGroupUID())) || !getAirplayReceiversList().equals(deviceInfoMessageProtobuf.getAirplayReceiversList()) || hasLinkAgent() != deviceInfoMessageProtobuf.hasLinkAgent()) {
            return false;
        }
        if ((hasLinkAgent() && !getLinkAgent().equals(deviceInfoMessageProtobuf.getLinkAgent())) || hasClusterID() != deviceInfoMessageProtobuf.hasClusterID()) {
            return false;
        }
        if ((hasClusterID() && !getClusterID().equals(deviceInfoMessageProtobuf.getClusterID())) || hasClusterLeaderID() != deviceInfoMessageProtobuf.hasClusterLeaderID()) {
            return false;
        }
        if ((hasClusterLeaderID() && !getClusterLeaderID().equals(deviceInfoMessageProtobuf.getClusterLeaderID())) || hasClusterType() != deviceInfoMessageProtobuf.hasClusterType()) {
            return false;
        }
        if ((hasClusterType() && getClusterType() != deviceInfoMessageProtobuf.getClusterType()) || hasIsClusterAware() != deviceInfoMessageProtobuf.hasIsClusterAware()) {
            return false;
        }
        if ((hasIsClusterAware() && getIsClusterAware() != deviceInfoMessageProtobuf.getIsClusterAware()) || hasModelID() != deviceInfoMessageProtobuf.hasModelID()) {
            return false;
        }
        if ((hasModelID() && !getModelID().equals(deviceInfoMessageProtobuf.getModelID())) || hasSupportsMultiplayer() != deviceInfoMessageProtobuf.hasSupportsMultiplayer()) {
            return false;
        }
        if ((hasSupportsMultiplayer() && getSupportsMultiplayer() != deviceInfoMessageProtobuf.getSupportsMultiplayer()) || hasRoutingContextID() != deviceInfoMessageProtobuf.hasRoutingContextID()) {
            return false;
        }
        if ((hasRoutingContextID() && !getRoutingContextID().equals(deviceInfoMessageProtobuf.getRoutingContextID())) || hasAirPlayGroupID() != deviceInfoMessageProtobuf.hasAirPlayGroupID()) {
            return false;
        }
        if ((hasAirPlayGroupID() && !getAirPlayGroupID().equals(deviceInfoMessageProtobuf.getAirPlayGroupID())) || hasSystemBooksApplication() != deviceInfoMessageProtobuf.hasSystemBooksApplication()) {
            return false;
        }
        if ((hasSystemBooksApplication() && !getSystemBooksApplication().equals(deviceInfoMessageProtobuf.getSystemBooksApplication())) || !getClusteredDevicesList().equals(deviceInfoMessageProtobuf.getClusteredDevicesList()) || hasParentGroupContainsDiscoverableGroupLeader() != deviceInfoMessageProtobuf.hasParentGroupContainsDiscoverableGroupLeader()) {
            return false;
        }
        if ((hasParentGroupContainsDiscoverableGroupLeader() && getParentGroupContainsDiscoverableGroupLeader() != deviceInfoMessageProtobuf.getParentGroupContainsDiscoverableGroupLeader()) || hasGroupContainsDiscoverableGroupLeader() != deviceInfoMessageProtobuf.hasGroupContainsDiscoverableGroupLeader()) {
            return false;
        }
        if ((hasGroupContainsDiscoverableGroupLeader() && getGroupContainsDiscoverableGroupLeader() != deviceInfoMessageProtobuf.getGroupContainsDiscoverableGroupLeader()) || hasLastKnownClusterType() != deviceInfoMessageProtobuf.hasLastKnownClusterType()) {
            return false;
        }
        if ((hasLastKnownClusterType() && getLastKnownClusterType() != deviceInfoMessageProtobuf.getLastKnownClusterType()) || !getAllClusteredDevicesList().equals(deviceInfoMessageProtobuf.getAllClusteredDevicesList()) || hasSupportsOutputContextSync() != deviceInfoMessageProtobuf.hasSupportsOutputContextSync()) {
            return false;
        }
        if ((hasSupportsOutputContextSync() && getSupportsOutputContextSync() != deviceInfoMessageProtobuf.getSupportsOutputContextSync()) || hasComputerName() != deviceInfoMessageProtobuf.hasComputerName()) {
            return false;
        }
        if ((hasComputerName() && !getComputerName().equals(deviceInfoMessageProtobuf.getComputerName())) || hasConfiguredClusterSize() != deviceInfoMessageProtobuf.hasConfiguredClusterSize()) {
            return false;
        }
        if ((hasConfiguredClusterSize() && getConfiguredClusterSize() != deviceInfoMessageProtobuf.getConfiguredClusterSize()) || hasPreferredEncoding() != deviceInfoMessageProtobuf.hasPreferredEncoding()) {
            return false;
        }
        if ((hasPreferredEncoding() && this.preferredEncoding_ != deviceInfoMessageProtobuf.preferredEncoding_) || hasLeaderDeviceInfo() != deviceInfoMessageProtobuf.hasLeaderDeviceInfo()) {
            return false;
        }
        if ((!hasLeaderDeviceInfo() || getLeaderDeviceInfo().equals(deviceInfoMessageProtobuf.getLeaderDeviceInfo())) && hasIsClusterLeader() == deviceInfoMessageProtobuf.hasIsClusterLeader()) {
            return (!hasIsClusterLeader() || getIsClusterLeader() == deviceInfoMessageProtobuf.getIsClusterLeader()) && getUnknownFields().equals(deviceInfoMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getAirPlayGroupID() {
        Object obj = this.airPlayGroupID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.airPlayGroupID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getAirPlayGroupIDBytes() {
        Object obj = this.airPlayGroupID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.airPlayGroupID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getAirplayReceivers(int i10) {
        return this.airplayReceivers_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getAirplayReceiversBytes(int i10) {
        return this.airplayReceivers_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getAirplayReceiversCount() {
        return this.airplayReceivers_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getAllClusteredDevices(int i10) {
        return this.allClusteredDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getAllClusteredDevicesCount() {
        return this.allClusteredDevices_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<DeviceInfoMessageProtobuf> getAllClusteredDevicesList() {
        return this.allClusteredDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int i10) {
        return this.allClusteredDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<? extends DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList() {
        return this.allClusteredDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getAllowsPairing() {
        return this.allowsPairing_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getApplicationBundleIdentifier() {
        Object obj = this.applicationBundleIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.applicationBundleIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getApplicationBundleIdentifierBytes() {
        Object obj = this.applicationBundleIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.applicationBundleIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getApplicationBundleVersion() {
        Object obj = this.applicationBundleVersion_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.applicationBundleVersion_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getApplicationBundleVersionBytes() {
        Object obj = this.applicationBundleVersion_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.applicationBundleVersion_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getBluetoothAddress() {
        return this.bluetoothAddress_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getClusterID() {
        Object obj = this.clusterID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.clusterID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getClusterIDBytes() {
        Object obj = this.clusterID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.clusterID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getClusterLeaderID() {
        Object obj = this.clusterLeaderID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.clusterLeaderID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getClusterLeaderIDBytes() {
        Object obj = this.clusterLeaderID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.clusterLeaderID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getClusterType() {
        return this.clusterType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getClusteredDevices(int i10) {
        return this.clusteredDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getClusteredDevicesCount() {
        return this.clusteredDevices_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<DeviceInfoMessageProtobuf> getClusteredDevicesList() {
        return this.clusteredDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int i10) {
        return this.clusteredDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<? extends DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList() {
        return this.clusteredDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getComputerName() {
        Object obj = this.computerName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.computerName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getComputerNameBytes() {
        Object obj = this.computerName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.computerName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getConfiguredClusterSize() {
        return this.configuredClusterSize_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getConnected() {
        return this.connected_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceClass getDeviceClass() {
        DeviceClass deviceClassForNumber = DeviceClass.forNumber(this.deviceClass_);
        return deviceClassForNumber == null ? DeviceClass.Invalid : deviceClassForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getDeviceUID() {
        Object obj = this.deviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.deviceUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getDeviceUIDBytes() {
        Object obj = this.deviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.deviceUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getGroupContainsDiscoverableGroupLeader() {
        return this.groupContainsDiscoverableGroupLeader_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getGroupName() {
        Object obj = this.groupName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.groupName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getGroupNameBytes() {
        Object obj = this.groupName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.groupName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getGroupUID() {
        Object obj = this.groupUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.groupUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getGroupUIDBytes() {
        Object obj = this.groupUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.groupUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getGroupedDevices(int i10) {
        return this.groupedDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getGroupedDevicesCount() {
        return this.groupedDevices_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<DeviceInfoMessageProtobuf> getGroupedDevicesList() {
        return this.groupedDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int i10) {
        return this.groupedDevices_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public List<? extends DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList() {
        return this.groupedDevices_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsAirplayActive() {
        return this.isAirplayActive_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsClusterAware() {
        return this.isClusterAware_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsClusterLeader() {
        return this.isClusterLeader_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsGroupLeader() {
        return this.isGroupLeader_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsProxyGroupPlayer() {
        return this.isProxyGroupPlayer_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLastKnownClusterType() {
        return this.lastKnownClusterType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLastSupportedMessageType() {
        return this.lastSupportedMessageType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getLeaderDeviceInfo() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.leaderDeviceInfo_;
        return deviceInfoMessageProtobuf == null ? getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.leaderDeviceInfo_;
        return deviceInfoMessageProtobuf == null ? getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getLinkAgent() {
        Object obj = this.linkAgent_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.linkAgent_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getLinkAgentBytes() {
        Object obj = this.linkAgent_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.linkAgent_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getLocalizedModelName() {
        Object obj = this.localizedModelName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedModelName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getLocalizedModelNameBytes() {
        Object obj = this.localizedModelName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedModelName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLogicalDeviceCount() {
        return this.logicalDeviceCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getManagedConfigDeviceID() {
        Object obj = this.managedConfigDeviceID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.managedConfigDeviceID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getManagedConfigDeviceIDBytes() {
        Object obj = this.managedConfigDeviceID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.managedConfigDeviceID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getModelID() {
        Object obj = this.modelID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.modelID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getModelIDBytes() {
        Object obj = this.modelID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.modelID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.name_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.name_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getParentGroupContainsDiscoverableGroupLeader() {
        return this.parentGroupContainsDiscoverableGroupLeader_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<DeviceInfoMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public PreferredEncoding getPreferredEncoding() {
        PreferredEncoding preferredEncodingForNumber = PreferredEncoding.forNumber(this.preferredEncoding_);
        return preferredEncodingForNumber == null ? PreferredEncoding.Default : preferredEncodingForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public long getProtocolVersion() {
        return this.protocolVersion_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getRoutingContextID() {
        Object obj = this.routingContextID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.routingContextID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getRoutingContextIDBytes() {
        Object obj = this.routingContextID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.routingContextID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getSenderDefaultGroupUID() {
        Object obj = this.senderDefaultGroupUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.senderDefaultGroupUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getSenderDefaultGroupUIDBytes() {
        Object obj = this.senderDefaultGroupUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.senderDefaultGroupUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.uniqueIdentifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += I.computeStringSize(3, this.localizedModelName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += I.computeStringSize(4, this.systemBuildVersion_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += I.computeStringSize(5, this.applicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += I.computeStringSize(6, this.applicationBundleVersion_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += AbstractC4896k.t(7, this.protocolVersion_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += AbstractC4896k.r(8, this.lastSupportedMessageType_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iComputeStringSize += AbstractC4896k.b(9);
        }
        if ((this.bitField0_ & 512) != 0) {
            iComputeStringSize += AbstractC4896k.b(10);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iComputeStringSize += AbstractC4896k.b(11);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iComputeStringSize += I.computeStringSize(12, this.systemMediaApplication_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            iComputeStringSize += AbstractC4896k.b(13);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            iComputeStringSize += AbstractC4896k.b(14);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            iComputeStringSize += AbstractC4896k.b(15);
        }
        if ((this.bitField0_ & 32768) != 0) {
            iComputeStringSize += AbstractC4896k.c(16, this.bluetoothAddress_);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            iComputeStringSize += AbstractC4896k.r(17, this.sharedQueueVersion_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            iComputeStringSize += I.computeStringSize(19, this.deviceUID_);
        }
        if ((this.bitField0_ & 262144) != 0) {
            iComputeStringSize += I.computeStringSize(20, this.managedConfigDeviceID_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            iComputeStringSize += AbstractC4896k.f(21, this.deviceClass_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            iComputeStringSize += AbstractC4896k.r(22, this.logicalDeviceCount_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            iComputeStringSize += AbstractC4896k.b(23);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            iComputeStringSize += AbstractC4896k.b(24);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            iComputeStringSize += I.computeStringSize(25, this.tightSyncUID_);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            iComputeStringSize += I.computeStringSize(26, this.groupUID_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            iComputeStringSize += I.computeStringSize(27, this.groupName_);
        }
        for (int i11 = 0; i11 < this.groupedDevices_.size(); i11++) {
            iComputeStringSize += AbstractC4896k.o(28, this.groupedDevices_.get(i11));
        }
        if ((this.bitField0_ & 67108864) != 0) {
            iComputeStringSize += AbstractC4896k.b(29);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            iComputeStringSize += AbstractC4896k.b(30);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            iComputeStringSize += I.computeStringSize(31, this.systemPodcastApplication_);
        }
        if ((this.bitField0_ & 536870912) != 0) {
            iComputeStringSize += I.computeStringSize(32, this.senderDefaultGroupUID_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i12 = 0; i12 < this.airplayReceivers_.size(); i12++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.airplayReceivers_.C(i12));
        }
        int size = (getAirplayReceiversList().size() * 2) + iComputeStringSize + iComputeStringSizeNoTag;
        if ((this.bitField0_ & C.BUFFER_FLAG_ENCRYPTED) != 0) {
            size += I.computeStringSize(34, this.linkAgent_);
        }
        if ((this.bitField0_ & Integer.MIN_VALUE) != 0) {
            size += I.computeStringSize(35, this.clusterID_);
        }
        if ((this.bitField1_ & 1) != 0) {
            size += I.computeStringSize(36, this.clusterLeaderID_);
        }
        if ((this.bitField1_ & 2) != 0) {
            size += AbstractC4896k.r(37, this.clusterType_);
        }
        if ((this.bitField1_ & 4) != 0) {
            size += AbstractC4896k.b(38);
        }
        if ((this.bitField1_ & 8) != 0) {
            size += I.computeStringSize(39, this.modelID_);
        }
        if ((this.bitField1_ & 16) != 0) {
            size += AbstractC4896k.b(40);
        }
        if ((this.bitField1_ & 32) != 0) {
            size += I.computeStringSize(41, this.routingContextID_);
        }
        if ((this.bitField1_ & 64) != 0) {
            size += I.computeStringSize(42, this.airPlayGroupID_);
        }
        if ((this.bitField1_ & 128) != 0) {
            size += I.computeStringSize(43, this.systemBooksApplication_);
        }
        for (int i13 = 0; i13 < this.clusteredDevices_.size(); i13++) {
            size += AbstractC4896k.o(44, this.clusteredDevices_.get(i13));
        }
        if ((this.bitField1_ & 256) != 0) {
            size += AbstractC4896k.b(45);
        }
        if ((this.bitField1_ & 512) != 0) {
            size += AbstractC4896k.b(46);
        }
        if ((this.bitField1_ & 1024) != 0) {
            size += AbstractC4896k.r(47, this.lastKnownClusterType_);
        }
        for (int i14 = 0; i14 < this.allClusteredDevices_.size(); i14++) {
            size += AbstractC4896k.o(48, this.allClusteredDevices_.get(i14));
        }
        if ((this.bitField1_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            size += AbstractC4896k.b(49);
        }
        if ((this.bitField1_ & 4096) != 0) {
            size += I.computeStringSize(50, this.computerName_);
        }
        if ((this.bitField1_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            size += AbstractC4896k.r(51, this.configuredClusterSize_);
        }
        if ((this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            size += AbstractC4896k.f(52, this.preferredEncoding_);
        }
        if ((this.bitField1_ & 32768) != 0) {
            size += AbstractC4896k.o(54, getLeaderDeviceInfo());
        }
        if ((this.bitField1_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            size += AbstractC4896k.b(55);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getSharedQueueVersion() {
        return this.sharedQueueVersion_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsACL() {
        return this.supportsACL_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsExtendedMotion() {
        return this.supportsExtendedMotion_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsMultiplayer() {
        return this.supportsMultiplayer_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsOutputContextSync() {
        return this.supportsOutputContextSync_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsSharedQueue() {
        return this.supportsSharedQueue_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsSystemPairing() {
        return this.supportsSystemPairing_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getSystemBooksApplication() {
        Object obj = this.systemBooksApplication_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.systemBooksApplication_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getSystemBooksApplicationBytes() {
        Object obj = this.systemBooksApplication_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.systemBooksApplication_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getSystemBuildVersion() {
        Object obj = this.systemBuildVersion_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.systemBuildVersion_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getSystemBuildVersionBytes() {
        Object obj = this.systemBuildVersion_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.systemBuildVersion_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getSystemMediaApplication() {
        Object obj = this.systemMediaApplication_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.systemMediaApplication_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getSystemMediaApplicationBytes() {
        Object obj = this.systemMediaApplication_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.systemMediaApplication_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getSystemPodcastApplication() {
        Object obj = this.systemPodcastApplication_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.systemPodcastApplication_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getSystemPodcastApplicationBytes() {
        Object obj = this.systemPodcastApplication_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.systemPodcastApplication_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getTightSyncUID() {
        Object obj = this.tightSyncUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.tightSyncUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getTightSyncUIDBytes() {
        Object obj = this.tightSyncUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.tightSyncUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getTightlySyncedGroup() {
        return this.tightlySyncedGroup_;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public String getUniqueIdentifier() {
        Object obj = this.uniqueIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.uniqueIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public AbstractC4890h getUniqueIdentifierBytes() {
        Object obj = this.uniqueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.uniqueIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasAirPlayGroupID() {
        return (this.bitField1_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasAllowsPairing() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasApplicationBundleIdentifier() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasApplicationBundleVersion() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasBluetoothAddress() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterID() {
        return (this.bitField0_ & Integer.MIN_VALUE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterLeaderID() {
        return (this.bitField1_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterType() {
        return (this.bitField1_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasComputerName() {
        return (this.bitField1_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasConfiguredClusterSize() {
        return (this.bitField1_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasConnected() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasDeviceClass() {
        return (this.bitField0_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasDeviceUID() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupContainsDiscoverableGroupLeader() {
        return (this.bitField1_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupName() {
        return (this.bitField0_ & 33554432) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupUID() {
        return (this.bitField0_ & 16777216) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsAirplayActive() {
        return (this.bitField0_ & 134217728) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsClusterAware() {
        return (this.bitField1_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsClusterLeader() {
        return (this.bitField1_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsGroupLeader() {
        return (this.bitField0_ & 67108864) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsProxyGroupPlayer() {
        return (this.bitField0_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLastKnownClusterType() {
        return (this.bitField1_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLastSupportedMessageType() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLeaderDeviceInfo() {
        return (this.bitField1_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLinkAgent() {
        return (this.bitField0_ & C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLocalizedModelName() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLogicalDeviceCount() {
        return (this.bitField0_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasManagedConfigDeviceID() {
        return (this.bitField0_ & 262144) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasModelID() {
        return (this.bitField1_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasParentGroupContainsDiscoverableGroupLeader() {
        return (this.bitField1_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasPreferredEncoding() {
        return (this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasProtocolVersion() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasRoutingContextID() {
        return (this.bitField1_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSenderDefaultGroupUID() {
        return (this.bitField0_ & 536870912) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSharedQueueVersion() {
        return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsACL() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsExtendedMotion() {
        return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsMultiplayer() {
        return (this.bitField1_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsOutputContextSync() {
        return (this.bitField1_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsSharedQueue() {
        return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsSystemPairing() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemBooksApplication() {
        return (this.bitField1_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemBuildVersion() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemMediaApplication() {
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemPodcastApplication() {
        return (this.bitField0_ & 268435456) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasTightSyncUID() {
        return (this.bitField0_ & 8388608) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasTightlySyncedGroup() {
        return (this.bitField0_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasUniqueIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getUniqueIdentifier().hashCode();
        }
        if (hasName()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getName().hashCode();
        }
        if (hasLocalizedModelName()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getLocalizedModelName().hashCode();
        }
        if (hasSystemBuildVersion()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getSystemBuildVersion().hashCode();
        }
        if (hasApplicationBundleIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getApplicationBundleIdentifier().hashCode();
        }
        if (hasApplicationBundleVersion()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getApplicationBundleVersion().hashCode();
        }
        if (hasProtocolVersion()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + K.c(getProtocolVersion());
        }
        if (hasLastSupportedMessageType()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getLastSupportedMessageType();
        }
        if (hasSupportsSystemPairing()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + K.b(getSupportsSystemPairing());
        }
        if (hasAllowsPairing()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + K.b(getAllowsPairing());
        }
        if (hasConnected()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + K.b(getConnected());
        }
        if (hasSystemMediaApplication()) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + getSystemMediaApplication().hashCode();
        }
        if (hasSupportsACL()) {
            iHashCode = b.a(iHashCode, 37, 13, 53) + K.b(getSupportsACL());
        }
        if (hasSupportsSharedQueue()) {
            iHashCode = b.a(iHashCode, 37, 14, 53) + K.b(getSupportsSharedQueue());
        }
        if (hasSupportsExtendedMotion()) {
            iHashCode = b.a(iHashCode, 37, 15, 53) + K.b(getSupportsExtendedMotion());
        }
        if (hasBluetoothAddress()) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getBluetoothAddress().hashCode();
        }
        if (hasSharedQueueVersion()) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + getSharedQueueVersion();
        }
        if (hasDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 19, 53) + getDeviceUID().hashCode();
        }
        if (hasManagedConfigDeviceID()) {
            iHashCode = b.a(iHashCode, 37, 20, 53) + getManagedConfigDeviceID().hashCode();
        }
        if (hasDeviceClass()) {
            iHashCode = b.a(iHashCode, 37, 21, 53) + this.deviceClass_;
        }
        if (hasLogicalDeviceCount()) {
            iHashCode = b.a(iHashCode, 37, 22, 53) + getLogicalDeviceCount();
        }
        if (hasTightlySyncedGroup()) {
            iHashCode = b.a(iHashCode, 37, 23, 53) + K.b(getTightlySyncedGroup());
        }
        if (hasIsProxyGroupPlayer()) {
            iHashCode = b.a(iHashCode, 37, 24, 53) + K.b(getIsProxyGroupPlayer());
        }
        if (hasTightSyncUID()) {
            iHashCode = b.a(iHashCode, 37, 25, 53) + getTightSyncUID().hashCode();
        }
        if (hasGroupUID()) {
            iHashCode = b.a(iHashCode, 37, 26, 53) + getGroupUID().hashCode();
        }
        if (hasGroupName()) {
            iHashCode = b.a(iHashCode, 37, 27, 53) + getGroupName().hashCode();
        }
        if (getGroupedDevicesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 28, 53) + getGroupedDevicesList().hashCode();
        }
        if (hasIsGroupLeader()) {
            iHashCode = b.a(iHashCode, 37, 29, 53) + K.b(getIsGroupLeader());
        }
        if (hasIsAirplayActive()) {
            iHashCode = b.a(iHashCode, 37, 30, 53) + K.b(getIsAirplayActive());
        }
        if (hasSystemPodcastApplication()) {
            iHashCode = b.a(iHashCode, 37, 31, 53) + getSystemPodcastApplication().hashCode();
        }
        if (hasSenderDefaultGroupUID()) {
            iHashCode = b.a(iHashCode, 37, 32, 53) + getSenderDefaultGroupUID().hashCode();
        }
        if (getAirplayReceiversCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 33, 53) + getAirplayReceiversList().hashCode();
        }
        if (hasLinkAgent()) {
            iHashCode = b.a(iHashCode, 37, 34, 53) + getLinkAgent().hashCode();
        }
        if (hasClusterID()) {
            iHashCode = b.a(iHashCode, 37, 35, 53) + getClusterID().hashCode();
        }
        if (hasClusterLeaderID()) {
            iHashCode = b.a(iHashCode, 37, 36, 53) + getClusterLeaderID().hashCode();
        }
        if (hasClusterType()) {
            iHashCode = b.a(iHashCode, 37, 37, 53) + getClusterType();
        }
        if (hasIsClusterAware()) {
            iHashCode = b.a(iHashCode, 37, 38, 53) + K.b(getIsClusterAware());
        }
        if (hasModelID()) {
            iHashCode = b.a(iHashCode, 37, 39, 53) + getModelID().hashCode();
        }
        if (hasSupportsMultiplayer()) {
            iHashCode = b.a(iHashCode, 37, 40, 53) + K.b(getSupportsMultiplayer());
        }
        if (hasRoutingContextID()) {
            iHashCode = b.a(iHashCode, 37, 41, 53) + getRoutingContextID().hashCode();
        }
        if (hasAirPlayGroupID()) {
            iHashCode = b.a(iHashCode, 37, 42, 53) + getAirPlayGroupID().hashCode();
        }
        if (hasSystemBooksApplication()) {
            iHashCode = b.a(iHashCode, 37, 43, 53) + getSystemBooksApplication().hashCode();
        }
        if (getClusteredDevicesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 44, 53) + getClusteredDevicesList().hashCode();
        }
        if (hasParentGroupContainsDiscoverableGroupLeader()) {
            iHashCode = b.a(iHashCode, 37, 45, 53) + K.b(getParentGroupContainsDiscoverableGroupLeader());
        }
        if (hasGroupContainsDiscoverableGroupLeader()) {
            iHashCode = b.a(iHashCode, 37, 46, 53) + K.b(getGroupContainsDiscoverableGroupLeader());
        }
        if (hasLastKnownClusterType()) {
            iHashCode = b.a(iHashCode, 37, 47, 53) + getLastKnownClusterType();
        }
        if (getAllClusteredDevicesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 48, 53) + getAllClusteredDevicesList().hashCode();
        }
        if (hasSupportsOutputContextSync()) {
            iHashCode = b.a(iHashCode, 37, 49, 53) + K.b(getSupportsOutputContextSync());
        }
        if (hasComputerName()) {
            iHashCode = b.a(iHashCode, 37, 50, 53) + getComputerName().hashCode();
        }
        if (hasConfiguredClusterSize()) {
            iHashCode = b.a(iHashCode, 37, 51, 53) + getConfiguredClusterSize();
        }
        if (hasPreferredEncoding()) {
            iHashCode = b.a(iHashCode, 37, 52, 53) + this.preferredEncoding_;
        }
        if (hasLeaderDeviceInfo()) {
            iHashCode = b.a(iHashCode, 37, 54, 53) + getLeaderDeviceInfo().hashCode();
        }
        if (hasIsClusterLeader()) {
            iHashCode = b.a(iHashCode, 37, 55, 53) + K.b(getIsClusterLeader());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable;
        fVar.c(DeviceInfoMessageProtobuf.class, Builder.class);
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
        return new DeviceInfoMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.localizedModelName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.systemBuildVersion_);
        }
        if ((this.bitField0_ & 16) != 0) {
            I.writeString(abstractC4896k, 5, this.applicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 6, this.applicationBundleVersion_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.T(7, this.protocolVersion_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.R(8, this.lastSupportedMessageType_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.x(9, this.supportsSystemPairing_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.x(10, this.allowsPairing_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC4896k.x(11, this.connected_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            I.writeString(abstractC4896k, 12, this.systemMediaApplication_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC4896k.x(13, this.supportsACL_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC4896k.x(14, this.supportsSharedQueue_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC4896k.x(15, this.supportsExtendedMotion_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC4896k.z(16, this.bluetoothAddress_);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC4896k.R(17, this.sharedQueueVersion_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            I.writeString(abstractC4896k, 19, this.deviceUID_);
        }
        if ((this.bitField0_ & 262144) != 0) {
            I.writeString(abstractC4896k, 20, this.managedConfigDeviceID_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            abstractC4896k.H(21, this.deviceClass_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            abstractC4896k.R(22, this.logicalDeviceCount_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            abstractC4896k.x(23, this.tightlySyncedGroup_);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            abstractC4896k.x(24, this.isProxyGroupPlayer_);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            I.writeString(abstractC4896k, 25, this.tightSyncUID_);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            I.writeString(abstractC4896k, 26, this.groupUID_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            I.writeString(abstractC4896k, 27, this.groupName_);
        }
        for (int i10 = 0; i10 < this.groupedDevices_.size(); i10++) {
            abstractC4896k.J(28, this.groupedDevices_.get(i10));
        }
        if ((this.bitField0_ & 67108864) != 0) {
            abstractC4896k.x(29, this.isGroupLeader_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            abstractC4896k.x(30, this.isAirplayActive_);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            I.writeString(abstractC4896k, 31, this.systemPodcastApplication_);
        }
        if ((this.bitField0_ & 536870912) != 0) {
            I.writeString(abstractC4896k, 32, this.senderDefaultGroupUID_);
        }
        for (int i11 = 0; i11 < this.airplayReceivers_.size(); i11++) {
            I.writeString(abstractC4896k, 33, this.airplayReceivers_.C(i11));
        }
        if ((this.bitField0_ & C.BUFFER_FLAG_ENCRYPTED) != 0) {
            I.writeString(abstractC4896k, 34, this.linkAgent_);
        }
        if ((this.bitField0_ & Integer.MIN_VALUE) != 0) {
            I.writeString(abstractC4896k, 35, this.clusterID_);
        }
        if ((1 & this.bitField1_) != 0) {
            I.writeString(abstractC4896k, 36, this.clusterLeaderID_);
        }
        if ((this.bitField1_ & 2) != 0) {
            abstractC4896k.R(37, this.clusterType_);
        }
        if ((this.bitField1_ & 4) != 0) {
            abstractC4896k.x(38, this.isClusterAware_);
        }
        if ((this.bitField1_ & 8) != 0) {
            I.writeString(abstractC4896k, 39, this.modelID_);
        }
        if ((this.bitField1_ & 16) != 0) {
            abstractC4896k.x(40, this.supportsMultiplayer_);
        }
        if ((this.bitField1_ & 32) != 0) {
            I.writeString(abstractC4896k, 41, this.routingContextID_);
        }
        if ((this.bitField1_ & 64) != 0) {
            I.writeString(abstractC4896k, 42, this.airPlayGroupID_);
        }
        if ((this.bitField1_ & 128) != 0) {
            I.writeString(abstractC4896k, 43, this.systemBooksApplication_);
        }
        for (int i12 = 0; i12 < this.clusteredDevices_.size(); i12++) {
            abstractC4896k.J(44, this.clusteredDevices_.get(i12));
        }
        if ((this.bitField1_ & 256) != 0) {
            abstractC4896k.x(45, this.parentGroupContainsDiscoverableGroupLeader_);
        }
        if ((this.bitField1_ & 512) != 0) {
            abstractC4896k.x(46, this.groupContainsDiscoverableGroupLeader_);
        }
        if ((this.bitField1_ & 1024) != 0) {
            abstractC4896k.R(47, this.lastKnownClusterType_);
        }
        for (int i13 = 0; i13 < this.allClusteredDevices_.size(); i13++) {
            abstractC4896k.J(48, this.allClusteredDevices_.get(i13));
        }
        if ((this.bitField1_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.x(49, this.supportsOutputContextSync_);
        }
        if ((this.bitField1_ & 4096) != 0) {
            I.writeString(abstractC4896k, 50, this.computerName_);
        }
        if ((this.bitField1_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC4896k.R(51, this.configuredClusterSize_);
        }
        if ((this.bitField1_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC4896k.H(52, this.preferredEncoding_);
        }
        if ((this.bitField1_ & 32768) != 0) {
            abstractC4896k.J(54, getLeaderDeviceInfo());
        }
        if ((this.bitField1_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC4896k.x(55, this.isClusterLeader_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private DeviceInfoMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.uniqueIdentifier_ = "";
        this.name_ = "";
        this.localizedModelName_ = "";
        this.systemBuildVersion_ = "";
        this.applicationBundleIdentifier_ = "";
        this.applicationBundleVersion_ = "";
        this.protocolVersion_ = 0L;
        this.lastSupportedMessageType_ = 0;
        this.supportsSystemPairing_ = false;
        this.allowsPairing_ = false;
        this.connected_ = false;
        this.systemMediaApplication_ = "";
        this.supportsACL_ = false;
        this.supportsSharedQueue_ = false;
        this.supportsExtendedMotion_ = false;
        this.bluetoothAddress_ = AbstractC4890h.f55854b;
        this.sharedQueueVersion_ = 0;
        this.deviceUID_ = "";
        this.managedConfigDeviceID_ = "";
        this.deviceClass_ = -1;
        this.logicalDeviceCount_ = 0;
        this.tightlySyncedGroup_ = false;
        this.isProxyGroupPlayer_ = false;
        this.tightSyncUID_ = "";
        this.groupUID_ = "";
        this.groupName_ = "";
        this.isGroupLeader_ = false;
        this.isAirplayActive_ = false;
        this.systemPodcastApplication_ = "";
        this.senderDefaultGroupUID_ = "";
        this.linkAgent_ = "";
        this.clusterID_ = "";
        this.clusterLeaderID_ = "";
        this.clusterType_ = 0;
        this.isClusterAware_ = false;
        this.modelID_ = "";
        this.supportsMultiplayer_ = false;
        this.routingContextID_ = "";
        this.airPlayGroupID_ = "";
        this.systemBooksApplication_ = "";
        this.parentGroupContainsDiscoverableGroupLeader_ = false;
        this.groupContainsDiscoverableGroupLeader_ = false;
        this.lastKnownClusterType_ = 2;
        this.supportsOutputContextSync_ = false;
        this.computerName_ = "";
        this.configuredClusterSize_ = 0;
        this.preferredEncoding_ = 0;
        this.isClusterLeader_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deviceInfoMessageProtobuf);
    }

    public static DeviceInfoMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public w0 getAirplayReceiversList() {
        return this.airplayReceivers_;
    }

    public static DeviceInfoMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static DeviceInfoMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static DeviceInfoMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DeviceInfoMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static DeviceInfoMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static DeviceInfoMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static DeviceInfoMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static DeviceInfoMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static DeviceInfoMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (DeviceInfoMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }

    private DeviceInfoMessageProtobuf() {
        this.uniqueIdentifier_ = "";
        this.name_ = "";
        this.localizedModelName_ = "";
        this.systemBuildVersion_ = "";
        this.applicationBundleIdentifier_ = "";
        this.applicationBundleVersion_ = "";
        this.protocolVersion_ = 0L;
        this.lastSupportedMessageType_ = 0;
        this.supportsSystemPairing_ = false;
        this.allowsPairing_ = false;
        this.connected_ = false;
        this.systemMediaApplication_ = "";
        this.supportsACL_ = false;
        this.supportsSharedQueue_ = false;
        this.supportsExtendedMotion_ = false;
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.bluetoothAddress_ = c0647h;
        this.sharedQueueVersion_ = 0;
        this.deviceUID_ = "";
        this.managedConfigDeviceID_ = "";
        this.deviceClass_ = -1;
        this.logicalDeviceCount_ = 0;
        this.tightlySyncedGroup_ = false;
        this.isProxyGroupPlayer_ = false;
        this.tightSyncUID_ = "";
        this.groupUID_ = "";
        this.groupName_ = "";
        this.isGroupLeader_ = false;
        this.isAirplayActive_ = false;
        this.systemPodcastApplication_ = "";
        this.senderDefaultGroupUID_ = "";
        this.linkAgent_ = "";
        this.clusterID_ = "";
        this.clusterLeaderID_ = "";
        this.clusterType_ = 0;
        this.isClusterAware_ = false;
        this.modelID_ = "";
        this.supportsMultiplayer_ = false;
        this.routingContextID_ = "";
        this.airPlayGroupID_ = "";
        this.systemBooksApplication_ = "";
        this.parentGroupContainsDiscoverableGroupLeader_ = false;
        this.groupContainsDiscoverableGroupLeader_ = false;
        this.lastKnownClusterType_ = 2;
        this.supportsOutputContextSync_ = false;
        this.computerName_ = "";
        this.configuredClusterSize_ = 0;
        this.preferredEncoding_ = 0;
        this.isClusterLeader_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.uniqueIdentifier_ = "";
        this.name_ = "";
        this.localizedModelName_ = "";
        this.systemBuildVersion_ = "";
        this.applicationBundleIdentifier_ = "";
        this.applicationBundleVersion_ = "";
        this.systemMediaApplication_ = "";
        this.bluetoothAddress_ = c0647h;
        this.deviceUID_ = "";
        this.managedConfigDeviceID_ = "";
        this.deviceClass_ = -1;
        this.tightSyncUID_ = "";
        this.groupUID_ = "";
        this.groupName_ = "";
        List<DeviceInfoMessageProtobuf> list = Collections.EMPTY_LIST;
        this.groupedDevices_ = list;
        this.systemPodcastApplication_ = "";
        this.senderDefaultGroupUID_ = "";
        this.airplayReceivers_ = P.f55801c;
        this.linkAgent_ = "";
        this.clusterID_ = "";
        this.clusterLeaderID_ = "";
        this.modelID_ = "";
        this.routingContextID_ = "";
        this.airPlayGroupID_ = "";
        this.systemBooksApplication_ = "";
        this.clusteredDevices_ = list;
        this.lastKnownClusterType_ = 2;
        this.allClusteredDevices_ = list;
        this.computerName_ = "";
        this.preferredEncoding_ = 0;
    }
}
