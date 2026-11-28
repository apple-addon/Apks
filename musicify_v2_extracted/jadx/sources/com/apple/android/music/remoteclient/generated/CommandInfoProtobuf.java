package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4882d;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.J;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.r;
import com.google.protobuf.w0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class CommandInfoProtobuf extends I implements CommandInfoProtobufOrBuilder {
    public static final int ACTIVE_FIELD_NUMBER = 3;
    public static final int CANSCRUB_FIELD_NUMBER = 16;
    public static final int COMMAND_FIELD_NUMBER = 1;
    public static final int CURRENTPLAYBACKSESSIONTYPES_FIELD_NUMBER = 24;
    public static final int CURRENTQUEUEENDACTION_FIELD_NUMBER = 26;
    public static final int DISABLEDREASON_FIELD_NUMBER = 28;
    public static final int ENABLED_FIELD_NUMBER = 2;
    public static final int LOCALIZEDSHORTTITLE_FIELD_NUMBER = 9;
    public static final int LOCALIZEDTITLE_FIELD_NUMBER = 5;
    public static final int MAXIMUMRATING_FIELD_NUMBER = 7;
    public static final int MINIMUMRATING_FIELD_NUMBER = 6;
    public static final int NUMAVAILABLESKIPS_FIELD_NUMBER = 14;
    public static final int PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 25;
    public static final int PREFERREDINTERVAL_FIELD_NUMBER = 4;
    public static final int PREFERREDPLAYBACKRATE_FIELD_NUMBER = 22;
    public static final int PRESENTATIONSTYLE_FIELD_NUMBER = 12;
    public static final int PROACTIVECOMMANDOPTIONS_FIELD_NUMBER = 30;
    public static final int REPEATMODE_FIELD_NUMBER = 10;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 11;
    public static final int SKIPFREQUENCY_FIELD_NUMBER = 15;
    public static final int SKIPINTERVAL_FIELD_NUMBER = 13;
    public static final int SLEEPTIMERFIREDATE_FIELD_NUMBER = 39;
    public static final int SLEEPTIMERSTOPMODE_FIELD_NUMBER = 38;
    public static final int SLEEPTIMERTIME_FIELD_NUMBER = 36;
    public static final int SUPPORTEDCUSTOMQUEUEIDENTIFIER_FIELD_NUMBER = 18;
    public static final int SUPPORTEDINSERTIONPOSITIONS_FIELD_NUMBER = 19;
    public static final int SUPPORTEDPLAYBACKQUEUETYPES_FIELD_NUMBER = 17;
    public static final int SUPPORTEDPLAYBACKSESSIONIDENTIFIERS_FIELD_NUMBER = 29;
    public static final int SUPPORTEDPLAYBACKSESSIONTYPES_FIELD_NUMBER = 23;
    public static final int SUPPORTEDQUEUEENDACTIONS_FIELD_NUMBER = 27;
    public static final int SUPPORTEDRATE_FIELD_NUMBER = 8;
    public static final int TAILINSERTIONCONTENTITEMID_FIELD_NUMBER = 40;
    public static final int UPNEXTITEMCOUNT_FIELD_NUMBER = 21;
    public static final int VOCALSCONTROLACTIVE_FIELD_NUMBER = 31;
    public static final int VOCALSCONTROLCONTINUOUS_FIELD_NUMBER = 35;
    public static final int VOCALSCONTROLLEVEL_FIELD_NUMBER = 32;
    public static final int VOCALSCONTROLMAXLEVEL_FIELD_NUMBER = 33;
    public static final int VOCALSCONTROLMINLEVEL_FIELD_NUMBER = 34;
    private static final long serialVersionUID = 0;
    private boolean active_;
    private int bitField0_;
    private int canScrub_;
    private int command_;
    private Q currentPlaybackSessionTypes_;
    private int currentQueueEndAction_;
    private int disabledReason_;
    private boolean enabled_;
    private volatile Object localizedShortTitle_;
    private volatile Object localizedTitle_;
    private float maximumRating_;
    private byte memoizedIsInitialized;
    private float minimumRating_;
    private int numAvailableSkips_;
    private volatile Object playbackSessionIdentifier_;
    private K.b preferredInterval_;
    private float preferredPlaybackRate_;
    private int presentationStyle_;
    private CommandOptionsProtobuf proactiveCommandOptions_;
    private int repeatMode_;
    private int shuffleMode_;
    private int skipFrequency_;
    private int skipInterval_;
    private double sleepTimerFireDate_;
    private int sleepTimerStopMode_;
    private double sleepTimerTime_;
    private Q supportedCustomQueueIdentifier_;
    private K.g supportedInsertionPositions_;
    private K.g supportedPlaybackQueueTypes_;
    private List<PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
    private Q supportedPlaybackSessionTypes_;
    private List<Integer> supportedQueueEndActions_;
    private K.f supportedRate_;
    private volatile Object tailInsertionContentItemID_;
    private int upNextItemCount_;
    private boolean vocalsControlActive_;
    private boolean vocalsControlContinuous_;
    private float vocalsControlLevel_;
    private float vocalsControlMaxLevel_;
    private float vocalsControlMinLevel_;
    private static final K.h.a<Integer, QueueEndActionProtobuf> supportedQueueEndActions_converter_ = new K.h.a<Integer, QueueEndActionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.1
        @Override // com.google.protobuf.K.h.a
        public QueueEndActionProtobuf convert(Integer num) {
            QueueEndActionProtobuf queueEndActionProtobufForNumber = QueueEndActionProtobuf.forNumber(num.intValue());
            return queueEndActionProtobufForNumber == null ? QueueEndActionProtobuf.Clear : queueEndActionProtobufForNumber;
        }
    };
    private static final CommandInfoProtobuf DEFAULT_INSTANCE = new CommandInfoProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<CommandInfoProtobuf> PARSER = new AbstractC4880c<CommandInfoProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.2
        @Override // com.google.protobuf.InterfaceC4912s0
        public CommandInfoProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = CommandInfoProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements CommandInfoProtobufOrBuilder {
        private boolean active_;
        private int bitField0_;
        private int bitField1_;
        private int canScrub_;
        private int command_;
        private Q currentPlaybackSessionTypes_;
        private int currentQueueEndAction_;
        private int disabledReason_;
        private boolean enabled_;
        private Object localizedShortTitle_;
        private Object localizedTitle_;
        private float maximumRating_;
        private float minimumRating_;
        private int numAvailableSkips_;
        private Object playbackSessionIdentifier_;
        private K.b preferredInterval_;
        private float preferredPlaybackRate_;
        private int presentationStyle_;
        private C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> proactiveCommandOptionsBuilder_;
        private CommandOptionsProtobuf proactiveCommandOptions_;
        private int repeatMode_;
        private int shuffleMode_;
        private int skipFrequency_;
        private int skipInterval_;
        private double sleepTimerFireDate_;
        private int sleepTimerStopMode_;
        private double sleepTimerTime_;
        private Q supportedCustomQueueIdentifier_;
        private K.g supportedInsertionPositions_;
        private K.g supportedPlaybackQueueTypes_;
        private z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> supportedPlaybackSessionIdentifiersBuilder_;
        private List<PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
        private Q supportedPlaybackSessionTypes_;
        private List<Integer> supportedQueueEndActions_;
        private K.f supportedRate_;
        private Object tailInsertionContentItemID_;
        private int upNextItemCount_;
        private boolean vocalsControlActive_;
        private boolean vocalsControlContinuous_;
        private float vocalsControlLevel_;
        private float vocalsControlMaxLevel_;
        private float vocalsControlMinLevel_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(CommandInfoProtobuf commandInfoProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                commandInfoProtobuf.command_ = this.command_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                commandInfoProtobuf.enabled_ = this.enabled_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                commandInfoProtobuf.active_ = this.active_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                commandInfoProtobuf.localizedTitle_ = this.localizedTitle_;
                i10 |= 8;
            }
            if ((i11 & 32) != 0) {
                commandInfoProtobuf.localizedShortTitle_ = this.localizedShortTitle_;
                i10 |= 16;
            }
            if ((i11 & 64) != 0) {
                commandInfoProtobuf.minimumRating_ = this.minimumRating_;
                i10 |= 32;
            }
            if ((i11 & 128) != 0) {
                commandInfoProtobuf.maximumRating_ = this.maximumRating_;
                i10 |= 64;
            }
            if ((i11 & 512) != 0) {
                commandInfoProtobuf.repeatMode_ = this.repeatMode_;
                i10 |= 128;
            }
            if ((i11 & 1024) != 0) {
                commandInfoProtobuf.shuffleMode_ = this.shuffleMode_;
                i10 |= 256;
            }
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                commandInfoProtobuf.presentationStyle_ = this.presentationStyle_;
                i10 |= 512;
            }
            if ((i11 & 4096) != 0) {
                commandInfoProtobuf.skipInterval_ = this.skipInterval_;
                i10 |= 1024;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                commandInfoProtobuf.numAvailableSkips_ = this.numAvailableSkips_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                commandInfoProtobuf.skipFrequency_ = this.skipFrequency_;
                i10 |= 4096;
            }
            if ((i11 & 32768) != 0) {
                commandInfoProtobuf.canScrub_ = this.canScrub_;
                i10 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & 524288) != 0) {
                commandInfoProtobuf.upNextItemCount_ = this.upNextItemCount_;
                i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 1048576) != 0) {
                commandInfoProtobuf.preferredPlaybackRate_ = this.preferredPlaybackRate_;
                i10 |= 32768;
            }
            if ((8388608 & i11) != 0) {
                commandInfoProtobuf.playbackSessionIdentifier_ = this.playbackSessionIdentifier_;
                i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((16777216 & i11) != 0) {
                commandInfoProtobuf.currentQueueEndAction_ = this.currentQueueEndAction_;
                i10 |= 131072;
            }
            if ((67108864 & i11) != 0) {
                commandInfoProtobuf.disabledReason_ = this.disabledReason_;
                i10 |= 262144;
            }
            if ((268435456 & i11) != 0) {
                C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
                commandInfoProtobuf.proactiveCommandOptions_ = c10 == null ? this.proactiveCommandOptions_ : (CommandOptionsProtobuf) c10.b();
                i10 |= 524288;
            }
            if ((536870912 & i11) != 0) {
                commandInfoProtobuf.vocalsControlActive_ = this.vocalsControlActive_;
                i10 |= 1048576;
            }
            if ((1073741824 & i11) != 0) {
                commandInfoProtobuf.vocalsControlLevel_ = this.vocalsControlLevel_;
                i10 |= 2097152;
            }
            if ((i11 & Integer.MIN_VALUE) != 0) {
                commandInfoProtobuf.vocalsControlMaxLevel_ = this.vocalsControlMaxLevel_;
                i10 |= 4194304;
            }
            commandInfoProtobuf.bitField0_ |= i10;
        }

        private void buildPartial1(CommandInfoProtobuf commandInfoProtobuf) {
            int i10;
            int i11 = this.bitField1_;
            if ((i11 & 1) != 0) {
                commandInfoProtobuf.vocalsControlMinLevel_ = this.vocalsControlMinLevel_;
                i10 = 8388608;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                commandInfoProtobuf.vocalsControlContinuous_ = this.vocalsControlContinuous_;
                i10 |= 16777216;
            }
            if ((i11 & 4) != 0) {
                commandInfoProtobuf.sleepTimerTime_ = this.sleepTimerTime_;
                i10 |= 33554432;
            }
            if ((i11 & 8) != 0) {
                commandInfoProtobuf.sleepTimerStopMode_ = this.sleepTimerStopMode_;
                i10 |= 67108864;
            }
            if ((i11 & 16) != 0) {
                commandInfoProtobuf.sleepTimerFireDate_ = this.sleepTimerFireDate_;
                i10 |= 134217728;
            }
            if ((i11 & 32) != 0) {
                commandInfoProtobuf.tailInsertionContentItemID_ = this.tailInsertionContentItemID_;
                i10 |= 268435456;
            }
            commandInfoProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(CommandInfoProtobuf commandInfoProtobuf) {
            int i10 = this.bitField0_;
            if ((i10 & 8) != 0) {
                ((AbstractC4882d) this.preferredInterval_).f55848a = false;
                this.bitField0_ = i10 & (-9);
            }
            commandInfoProtobuf.preferredInterval_ = this.preferredInterval_;
            int i11 = this.bitField0_;
            if ((i11 & 256) != 0) {
                ((AbstractC4882d) this.supportedRate_).f55848a = false;
                this.bitField0_ = i11 & (-257);
            }
            commandInfoProtobuf.supportedRate_ = this.supportedRate_;
            int i12 = this.bitField0_;
            if ((65536 & i12) != 0) {
                ((AbstractC4882d) this.supportedPlaybackQueueTypes_).f55848a = false;
                this.bitField0_ = i12 & (-65537);
            }
            commandInfoProtobuf.supportedPlaybackQueueTypes_ = this.supportedPlaybackQueueTypes_;
            if ((this.bitField0_ & 131072) != 0) {
                this.supportedCustomQueueIdentifier_ = this.supportedCustomQueueIdentifier_.o();
                this.bitField0_ &= -131073;
            }
            commandInfoProtobuf.supportedCustomQueueIdentifier_ = this.supportedCustomQueueIdentifier_;
            int i13 = this.bitField0_;
            if ((262144 & i13) != 0) {
                ((AbstractC4882d) this.supportedInsertionPositions_).f55848a = false;
                this.bitField0_ = i13 & (-262145);
            }
            commandInfoProtobuf.supportedInsertionPositions_ = this.supportedInsertionPositions_;
            if ((this.bitField0_ & 2097152) != 0) {
                this.supportedPlaybackSessionTypes_ = this.supportedPlaybackSessionTypes_.o();
                this.bitField0_ &= -2097153;
            }
            commandInfoProtobuf.supportedPlaybackSessionTypes_ = this.supportedPlaybackSessionTypes_;
            if ((this.bitField0_ & 4194304) != 0) {
                this.currentPlaybackSessionTypes_ = this.currentPlaybackSessionTypes_.o();
                this.bitField0_ &= -4194305;
            }
            commandInfoProtobuf.currentPlaybackSessionTypes_ = this.currentPlaybackSessionTypes_;
            if ((this.bitField0_ & 33554432) != 0) {
                this.supportedQueueEndActions_ = Collections.unmodifiableList(this.supportedQueueEndActions_);
                this.bitField0_ &= -33554433;
            }
            commandInfoProtobuf.supportedQueueEndActions_ = this.supportedQueueEndActions_;
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                commandInfoProtobuf.supportedPlaybackSessionIdentifiers_ = z0Var.g();
                return;
            }
            if ((this.bitField0_ & 134217728) != 0) {
                this.supportedPlaybackSessionIdentifiers_ = Collections.unmodifiableList(this.supportedPlaybackSessionIdentifiers_);
                this.bitField0_ &= -134217729;
            }
            commandInfoProtobuf.supportedPlaybackSessionIdentifiers_ = this.supportedPlaybackSessionIdentifiers_;
        }

        private void ensureCurrentPlaybackSessionTypesIsMutable() {
            if ((this.bitField0_ & 4194304) == 0) {
                this.currentPlaybackSessionTypes_ = new P(this.currentPlaybackSessionTypes_);
                this.bitField0_ |= 4194304;
            }
        }

        private void ensurePreferredIntervalIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.preferredInterval_ = I.mutableCopy(this.preferredInterval_);
                this.bitField0_ |= 8;
            }
        }

        private void ensureSupportedCustomQueueIdentifierIsMutable() {
            if ((this.bitField0_ & 131072) == 0) {
                this.supportedCustomQueueIdentifier_ = new P(this.supportedCustomQueueIdentifier_);
                this.bitField0_ |= 131072;
            }
        }

        private void ensureSupportedInsertionPositionsIsMutable() {
            if ((this.bitField0_ & 262144) == 0) {
                this.supportedInsertionPositions_ = I.mutableCopy(this.supportedInsertionPositions_);
                this.bitField0_ |= 262144;
            }
        }

        private void ensureSupportedPlaybackQueueTypesIsMutable() {
            if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                this.supportedPlaybackQueueTypes_ = I.mutableCopy(this.supportedPlaybackQueueTypes_);
                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
        }

        private void ensureSupportedPlaybackSessionIdentifiersIsMutable() {
            if ((this.bitField0_ & 134217728) == 0) {
                this.supportedPlaybackSessionIdentifiers_ = new ArrayList(this.supportedPlaybackSessionIdentifiers_);
                this.bitField0_ |= 134217728;
            }
        }

        private void ensureSupportedPlaybackSessionTypesIsMutable() {
            if ((this.bitField0_ & 2097152) == 0) {
                this.supportedPlaybackSessionTypes_ = new P(this.supportedPlaybackSessionTypes_);
                this.bitField0_ |= 2097152;
            }
        }

        private void ensureSupportedQueueEndActionsIsMutable() {
            if ((this.bitField0_ & 33554432) == 0) {
                this.supportedQueueEndActions_ = new ArrayList(this.supportedQueueEndActions_);
                this.bitField0_ |= 33554432;
            }
        }

        private void ensureSupportedRateIsMutable() {
            if ((this.bitField0_ & 256) == 0) {
                this.supportedRate_ = I.mutableCopy(this.supportedRate_);
                this.bitField0_ |= 256;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor;
        }

        private C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> getProactiveCommandOptionsFieldBuilder() {
            if (this.proactiveCommandOptionsBuilder_ == null) {
                this.proactiveCommandOptionsBuilder_ = new C0<>(getProactiveCommandOptions(), getParentForChildren(), isClean());
                this.proactiveCommandOptions_ = null;
            }
            return this.proactiveCommandOptionsBuilder_;
        }

        private z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersFieldBuilder() {
            if (this.supportedPlaybackSessionIdentifiersBuilder_ == null) {
                this.supportedPlaybackSessionIdentifiersBuilder_ = new z0<>(this.supportedPlaybackSessionIdentifiers_, (this.bitField0_ & 134217728) != 0, getParentForChildren(), isClean());
                this.supportedPlaybackSessionIdentifiers_ = null;
            }
            return this.supportedPlaybackSessionIdentifiersBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getSupportedPlaybackSessionIdentifiersFieldBuilder();
                getProactiveCommandOptionsFieldBuilder();
            }
        }

        public Builder addAllCurrentPlaybackSessionTypes(Iterable<String> iterable) {
            ensureCurrentPlaybackSessionTypesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.currentPlaybackSessionTypes_);
            onChanged();
            return this;
        }

        public Builder addAllPreferredInterval(Iterable<? extends Double> iterable) {
            ensurePreferredIntervalIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.preferredInterval_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedCustomQueueIdentifier(Iterable<String> iterable) {
            ensureSupportedCustomQueueIdentifierIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedCustomQueueIdentifier_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedInsertionPositions(Iterable<? extends Integer> iterable) {
            ensureSupportedInsertionPositionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedInsertionPositions_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackQueueTypes(Iterable<? extends Integer> iterable) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackQueueTypes_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackSessionIdentifiers(Iterable<? extends PreloadedPlaybackSessionInfo> iterable) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackSessionIdentifiers_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackSessionTypes(Iterable<String> iterable) {
            ensureSupportedPlaybackSessionTypesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackSessionTypes_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedQueueEndActions(Iterable<? extends QueueEndActionProtobuf> iterable) {
            ensureSupportedQueueEndActionsIsMutable();
            Iterator<? extends QueueEndActionProtobuf> it = iterable.iterator();
            while (it.hasNext()) {
                this.supportedQueueEndActions_.add(Integer.valueOf(it.next().getNumber()));
            }
            onChanged();
            return this;
        }

        public Builder addAllSupportedRate(Iterable<? extends Float> iterable) {
            ensureSupportedRateIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedRate_);
            onChanged();
            return this;
        }

        public Builder addCurrentPlaybackSessionTypes(String str) {
            str.getClass();
            ensureCurrentPlaybackSessionTypesIsMutable();
            this.currentPlaybackSessionTypes_.add(str);
            onChanged();
            return this;
        }

        public Builder addCurrentPlaybackSessionTypesBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureCurrentPlaybackSessionTypesIsMutable();
            this.currentPlaybackSessionTypes_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addPreferredInterval(double d10) {
            ensurePreferredIntervalIsMutable();
            ((r) this.preferredInterval_).e(d10);
            onChanged();
            return this;
        }

        public Builder addSupportedCustomQueueIdentifier(String str) {
            str.getClass();
            ensureSupportedCustomQueueIdentifierIsMutable();
            this.supportedCustomQueueIdentifier_.add(str);
            onChanged();
            return this;
        }

        public Builder addSupportedCustomQueueIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureSupportedCustomQueueIdentifierIsMutable();
            this.supportedCustomQueueIdentifier_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addSupportedInsertionPositions(int i10) {
            ensureSupportedInsertionPositionsIsMutable();
            ((J) this.supportedInsertionPositions_).e(i10);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackQueueTypes(int i10) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            ((J) this.supportedPlaybackQueueTypes_).e(i10);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                z0Var.f(preloadedPlaybackSessionInfo);
                return this;
            }
            preloadedPlaybackSessionInfo.getClass();
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            this.supportedPlaybackSessionIdentifiers_.add(preloadedPlaybackSessionInfo);
            onChanged();
            return this;
        }

        public PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder() {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().d(PreloadedPlaybackSessionInfo.getDefaultInstance());
        }

        public Builder addSupportedPlaybackSessionTypes(String str) {
            str.getClass();
            ensureSupportedPlaybackSessionTypesIsMutable();
            this.supportedPlaybackSessionTypes_.add(str);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionTypesBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureSupportedPlaybackSessionTypesIsMutable();
            this.supportedPlaybackSessionTypes_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addSupportedQueueEndActions(QueueEndActionProtobuf queueEndActionProtobuf) {
            queueEndActionProtobuf.getClass();
            ensureSupportedQueueEndActionsIsMutable();
            this.supportedQueueEndActions_.add(Integer.valueOf(queueEndActionProtobuf.getNumber()));
            onChanged();
            return this;
        }

        public Builder addSupportedRate(float f10) {
            ensureSupportedRateIsMutable();
            ((F) this.supportedRate_).e(f10);
            onChanged();
            return this;
        }

        public Builder clearActive() {
            this.bitField0_ &= -5;
            this.active_ = false;
            onChanged();
            return this;
        }

        public Builder clearCanScrub() {
            this.bitField0_ &= -32769;
            this.canScrub_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCommand() {
            this.bitField0_ &= -2;
            this.command_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCurrentPlaybackSessionTypes() {
            this.currentPlaybackSessionTypes_ = P.f55801c;
            this.bitField0_ &= -4194305;
            onChanged();
            return this;
        }

        public Builder clearCurrentQueueEndAction() {
            this.bitField0_ &= -16777217;
            this.currentQueueEndAction_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDisabledReason() {
            this.bitField0_ &= -67108865;
            this.disabledReason_ = 0;
            onChanged();
            return this;
        }

        public Builder clearEnabled() {
            this.bitField0_ &= -3;
            this.enabled_ = false;
            onChanged();
            return this;
        }

        public Builder clearLocalizedShortTitle() {
            this.localizedShortTitle_ = CommandInfoProtobuf.getDefaultInstance().getLocalizedShortTitle();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearLocalizedTitle() {
            this.localizedTitle_ = CommandInfoProtobuf.getDefaultInstance().getLocalizedTitle();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearMaximumRating() {
            this.bitField0_ &= -129;
            this.maximumRating_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearMinimumRating() {
            this.bitField0_ &= -65;
            this.minimumRating_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearNumAvailableSkips() {
            this.bitField0_ &= -8193;
            this.numAvailableSkips_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlaybackSessionIdentifier() {
            this.playbackSessionIdentifier_ = CommandInfoProtobuf.getDefaultInstance().getPlaybackSessionIdentifier();
            this.bitField0_ &= -8388609;
            onChanged();
            return this;
        }

        public Builder clearPreferredInterval() {
            this.preferredInterval_ = I.emptyDoubleList();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearPreferredPlaybackRate() {
            this.bitField0_ &= -1048577;
            this.preferredPlaybackRate_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearPresentationStyle() {
            this.bitField0_ &= -2049;
            this.presentationStyle_ = 0;
            onChanged();
            return this;
        }

        public Builder clearProactiveCommandOptions() {
            this.bitField0_ &= -268435457;
            this.proactiveCommandOptions_ = null;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.proactiveCommandOptionsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearRepeatMode() {
            this.bitField0_ &= -513;
            this.repeatMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearShuffleMode() {
            this.bitField0_ &= -1025;
            this.shuffleMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSkipFrequency() {
            this.bitField0_ &= -16385;
            this.skipFrequency_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSkipInterval() {
            this.bitField0_ &= -4097;
            this.skipInterval_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSleepTimerFireDate() {
            this.bitField1_ &= -17;
            this.sleepTimerFireDate_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearSleepTimerStopMode() {
            this.bitField1_ &= -9;
            this.sleepTimerStopMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSleepTimerTime() {
            this.bitField1_ &= -5;
            this.sleepTimerTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearSupportedCustomQueueIdentifier() {
            this.supportedCustomQueueIdentifier_ = P.f55801c;
            this.bitField0_ &= -131073;
            onChanged();
            return this;
        }

        public Builder clearSupportedInsertionPositions() {
            this.supportedInsertionPositions_ = I.emptyIntList();
            this.bitField0_ &= -262145;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackQueueTypes() {
            this.supportedPlaybackQueueTypes_ = I.emptyIntList();
            this.bitField0_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackSessionIdentifiers() {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.supportedPlaybackSessionIdentifiers_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -134217729;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackSessionTypes() {
            this.supportedPlaybackSessionTypes_ = P.f55801c;
            this.bitField0_ &= -2097153;
            onChanged();
            return this;
        }

        public Builder clearSupportedQueueEndActions() {
            this.supportedQueueEndActions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -33554433;
            onChanged();
            return this;
        }

        public Builder clearSupportedRate() {
            this.supportedRate_ = I.emptyFloatList();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearTailInsertionContentItemID() {
            this.tailInsertionContentItemID_ = CommandInfoProtobuf.getDefaultInstance().getTailInsertionContentItemID();
            this.bitField1_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearUpNextItemCount() {
            this.bitField0_ &= -524289;
            this.upNextItemCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVocalsControlActive() {
            this.bitField0_ &= -536870913;
            this.vocalsControlActive_ = false;
            onChanged();
            return this;
        }

        public Builder clearVocalsControlContinuous() {
            this.bitField1_ &= -3;
            this.vocalsControlContinuous_ = false;
            onChanged();
            return this;
        }

        public Builder clearVocalsControlLevel() {
            this.bitField0_ &= -1073741825;
            this.vocalsControlLevel_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearVocalsControlMaxLevel() {
            this.bitField0_ &= Log.LOG_LEVEL_OFF;
            this.vocalsControlMaxLevel_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearVocalsControlMinLevel() {
            this.bitField1_ &= -2;
            this.vocalsControlMinLevel_ = 0.0f;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getActive() {
            return this.active_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getCanScrub() {
            return this.canScrub_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public CommandProtobuf getCommand() {
            CommandProtobuf commandProtobufForNumber = CommandProtobuf.forNumber(this.command_);
            return commandProtobufForNumber == null ? CommandProtobuf.CommandProtobuf_Unknown : commandProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getCurrentPlaybackSessionTypes(int i10) {
            return this.currentPlaybackSessionTypes_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getCurrentPlaybackSessionTypesBytes(int i10) {
            return this.currentPlaybackSessionTypes_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getCurrentPlaybackSessionTypesCount() {
            return this.currentPlaybackSessionTypes_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public QueueEndActionProtobuf getCurrentQueueEndAction() {
            QueueEndActionProtobuf queueEndActionProtobufForNumber = QueueEndActionProtobuf.forNumber(this.currentQueueEndAction_);
            return queueEndActionProtobufForNumber == null ? QueueEndActionProtobuf.Clear : queueEndActionProtobufForNumber;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public DisabledReasonProtobuf getDisabledReason() {
            DisabledReasonProtobuf disabledReasonProtobufForNumber = DisabledReasonProtobuf.forNumber(this.disabledReason_);
            return disabledReasonProtobufForNumber == null ? DisabledReasonProtobuf.Unknown : disabledReasonProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getEnabled() {
            return this.enabled_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getLocalizedShortTitle() {
            Object obj = this.localizedShortTitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedShortTitle_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getLocalizedShortTitleBytes() {
            Object obj = this.localizedShortTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedShortTitle_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getLocalizedTitle() {
            Object obj = this.localizedTitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedTitle_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getLocalizedTitleBytes() {
            Object obj = this.localizedTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedTitle_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getMaximumRating() {
            return this.maximumRating_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getMinimumRating() {
            return this.minimumRating_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getNumAvailableSkips() {
            return this.numAvailableSkips_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getPlaybackSessionIdentifier() {
            Object obj = this.playbackSessionIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackSessionIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getPlaybackSessionIdentifierBytes() {
            Object obj = this.playbackSessionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackSessionIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getPreferredInterval(int i10) {
            r rVar = (r) this.preferredInterval_;
            rVar.f(i10);
            return rVar.f56453b[i10];
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getPreferredIntervalCount() {
            return this.preferredInterval_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<Double> getPreferredIntervalList() {
            return (this.bitField0_ & 8) != 0 ? Collections.unmodifiableList(this.preferredInterval_) : this.preferredInterval_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getPreferredPlaybackRate() {
            return this.preferredPlaybackRate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getPresentationStyle() {
            return this.presentationStyle_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public CommandOptionsProtobuf getProactiveCommandOptions() {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 != null) {
                return (CommandOptionsProtobuf) c10.e();
            }
            CommandOptionsProtobuf commandOptionsProtobuf = this.proactiveCommandOptions_;
            return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
        }

        public CommandOptionsProtobuf.Builder getProactiveCommandOptionsBuilder() {
            this.bitField0_ |= 268435456;
            onChanged();
            return (CommandOptionsProtobuf.Builder) getProactiveCommandOptionsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder() {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 != null) {
                return (CommandOptionsProtobufOrBuilder) c10.f();
            }
            CommandOptionsProtobuf commandOptionsProtobuf = this.proactiveCommandOptions_;
            return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
            return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public ShuffleModeProtobuf getShuffleMode() {
            ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
            return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSkipFrequency() {
            return this.skipFrequency_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSkipInterval() {
            return this.skipInterval_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getSleepTimerFireDate() {
            return this.sleepTimerFireDate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public SleepTimerStopModeProtobuf getSleepTimerStopMode() {
            SleepTimerStopModeProtobuf sleepTimerStopModeProtobufForNumber = SleepTimerStopModeProtobuf.forNumber(this.sleepTimerStopMode_);
            return sleepTimerStopModeProtobufForNumber == null ? SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off : sleepTimerStopModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getSleepTimerTime() {
            return this.sleepTimerTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getSupportedCustomQueueIdentifier(int i10) {
            return this.supportedCustomQueueIdentifier_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getSupportedCustomQueueIdentifierBytes(int i10) {
            return this.supportedCustomQueueIdentifier_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedCustomQueueIdentifierCount() {
            return this.supportedCustomQueueIdentifier_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedInsertionPositions(int i10) {
            return ((J) this.supportedInsertionPositions_).g(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedInsertionPositionsCount() {
            return this.supportedInsertionPositions_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<Integer> getSupportedInsertionPositionsList() {
            return (this.bitField0_ & 262144) != 0 ? Collections.unmodifiableList(this.supportedInsertionPositions_) : this.supportedInsertionPositions_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackQueueTypes(int i10) {
            return ((J) this.supportedPlaybackQueueTypes_).g(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackQueueTypesCount() {
            return this.supportedPlaybackQueueTypes_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<Integer> getSupportedPlaybackQueueTypesList() {
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? Collections.unmodifiableList(this.supportedPlaybackQueueTypes_) : this.supportedPlaybackQueueTypes_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int i10) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            return z0Var == null ? this.supportedPlaybackSessionIdentifiers_.get(i10) : (PreloadedPlaybackSessionInfo) z0Var.m(i10, false);
        }

        public PreloadedPlaybackSessionInfo.Builder getSupportedPlaybackSessionIdentifiersBuilder(int i10) {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().k(i10);
        }

        public List<PreloadedPlaybackSessionInfo.Builder> getSupportedPlaybackSessionIdentifiersBuilderList() {
            return getSupportedPlaybackSessionIdentifiersFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackSessionIdentifiersCount() {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            return z0Var == null ? this.supportedPlaybackSessionIdentifiers_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList() {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.supportedPlaybackSessionIdentifiers_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int i10) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            return z0Var == null ? this.supportedPlaybackSessionIdentifiers_.get(i10) : (PreloadedPlaybackSessionInfoOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<? extends PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList() {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.supportedPlaybackSessionIdentifiers_);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getSupportedPlaybackSessionTypes(int i10) {
            return this.supportedPlaybackSessionTypes_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getSupportedPlaybackSessionTypesBytes(int i10) {
            return this.supportedPlaybackSessionTypes_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackSessionTypesCount() {
            return this.supportedPlaybackSessionTypes_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public QueueEndActionProtobuf getSupportedQueueEndActions(int i10) {
            return (QueueEndActionProtobuf) CommandInfoProtobuf.supportedQueueEndActions_converter_.convert(this.supportedQueueEndActions_.get(i10));
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedQueueEndActionsCount() {
            return this.supportedQueueEndActions_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<QueueEndActionProtobuf> getSupportedQueueEndActionsList() {
            return new K.h(this.supportedQueueEndActions_, CommandInfoProtobuf.supportedQueueEndActions_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getSupportedRate(int i10) {
            F f10 = (F) this.supportedRate_;
            f10.f(i10);
            return f10.f55672b[i10];
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedRateCount() {
            return this.supportedRate_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<Float> getSupportedRateList() {
            return (this.bitField0_ & 256) != 0 ? Collections.unmodifiableList(this.supportedRate_) : this.supportedRate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getTailInsertionContentItemID() {
            Object obj = this.tailInsertionContentItemID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.tailInsertionContentItemID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC4890h getTailInsertionContentItemIDBytes() {
            Object obj = this.tailInsertionContentItemID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.tailInsertionContentItemID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getUpNextItemCount() {
            return this.upNextItemCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getVocalsControlActive() {
            return this.vocalsControlActive_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getVocalsControlContinuous() {
            return this.vocalsControlContinuous_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlLevel() {
            return this.vocalsControlLevel_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlMaxLevel() {
            return this.vocalsControlMaxLevel_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlMinLevel() {
            return this.vocalsControlMinLevel_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasActive() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCanScrub() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCommand() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCurrentQueueEndAction() {
            return (this.bitField0_ & 16777216) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasDisabledReason() {
            return (this.bitField0_ & 67108864) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasEnabled() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasLocalizedShortTitle() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasLocalizedTitle() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasMaximumRating() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasMinimumRating() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasNumAvailableSkips() {
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPlaybackSessionIdentifier() {
            return (this.bitField0_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPreferredPlaybackRate() {
            return (this.bitField0_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPresentationStyle() {
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasProactiveCommandOptions() {
            return (this.bitField0_ & 268435456) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasRepeatMode() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasShuffleMode() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSkipFrequency() {
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSkipInterval() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerFireDate() {
            return (this.bitField1_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerStopMode() {
            return (this.bitField1_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerTime() {
            return (this.bitField1_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasTailInsertionContentItemID() {
            return (this.bitField1_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasUpNextItemCount() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlActive() {
            return (this.bitField0_ & 536870912) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlContinuous() {
            return (this.bitField1_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlLevel() {
            return (this.bitField0_ & C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMaxLevel() {
            return (this.bitField0_ & Integer.MIN_VALUE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMinLevel() {
            return (this.bitField1_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable;
            fVar.c(CommandInfoProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasProactiveCommandOptions() || getProactiveCommandOptions().isInitialized();
        }

        public Builder mergeProactiveCommandOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            CommandOptionsProtobuf commandOptionsProtobuf2;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 != null) {
                c10.g(commandOptionsProtobuf);
            } else if ((this.bitField0_ & 268435456) == 0 || (commandOptionsProtobuf2 = this.proactiveCommandOptions_) == null || commandOptionsProtobuf2 == CommandOptionsProtobuf.getDefaultInstance()) {
                this.proactiveCommandOptions_ = commandOptionsProtobuf;
            } else {
                getProactiveCommandOptionsBuilder().mergeFrom(commandOptionsProtobuf);
            }
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder removeSupportedPlaybackSessionIdentifiers(int i10) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            this.supportedPlaybackSessionIdentifiers_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setActive(boolean z10) {
            this.active_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setCanScrub(int i10) {
            this.canScrub_ = i10;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setCommand(CommandProtobuf commandProtobuf) {
            commandProtobuf.getClass();
            this.bitField0_ |= 1;
            this.command_ = commandProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setCurrentPlaybackSessionTypes(int i10, String str) {
            str.getClass();
            ensureCurrentPlaybackSessionTypesIsMutable();
            this.currentPlaybackSessionTypes_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setCurrentQueueEndAction(QueueEndActionProtobuf queueEndActionProtobuf) {
            queueEndActionProtobuf.getClass();
            this.bitField0_ |= 16777216;
            this.currentQueueEndAction_ = queueEndActionProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setDisabledReason(DisabledReasonProtobuf disabledReasonProtobuf) {
            disabledReasonProtobuf.getClass();
            this.bitField0_ |= 67108864;
            this.disabledReason_ = disabledReasonProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setEnabled(boolean z10) {
            this.enabled_ = z10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLocalizedShortTitle(String str) {
            str.getClass();
            this.localizedShortTitle_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setLocalizedShortTitleBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedShortTitle_ = abstractC4890h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setLocalizedTitle(String str) {
            str.getClass();
            this.localizedTitle_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setLocalizedTitleBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedTitle_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setMaximumRating(float f10) {
            this.maximumRating_ = f10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setMinimumRating(float f10) {
            this.minimumRating_ = f10;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setNumAvailableSkips(int i10) {
            this.numAvailableSkips_ = i10;
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionIdentifier(String str) {
            str.getClass();
            this.playbackSessionIdentifier_ = str;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackSessionIdentifier_ = abstractC4890h;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setPreferredInterval(int i10, double d10) {
            ensurePreferredIntervalIsMutable();
            r rVar = (r) this.preferredInterval_;
            rVar.d();
            rVar.f(i10);
            double[] dArr = rVar.f56453b;
            double d11 = dArr[i10];
            dArr[i10] = d10;
            onChanged();
            return this;
        }

        public Builder setPreferredPlaybackRate(float f10) {
            this.preferredPlaybackRate_ = f10;
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setPresentationStyle(int i10) {
            this.presentationStyle_ = i10;
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setProactiveCommandOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 == null) {
                commandOptionsProtobuf.getClass();
                this.proactiveCommandOptions_ = commandOptionsProtobuf;
            } else {
                c10.i(commandOptionsProtobuf);
            }
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setRepeatMode(RepeatModeProtobuf repeatModeProtobuf) {
            repeatModeProtobuf.getClass();
            this.bitField0_ |= 512;
            this.repeatMode_ = repeatModeProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setShuffleMode(ShuffleModeProtobuf shuffleModeProtobuf) {
            shuffleModeProtobuf.getClass();
            this.bitField0_ |= 1024;
            this.shuffleMode_ = shuffleModeProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setSkipFrequency(int i10) {
            this.skipFrequency_ = i10;
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setSkipInterval(int i10) {
            this.skipInterval_ = i10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setSleepTimerFireDate(double d10) {
            this.sleepTimerFireDate_ = d10;
            this.bitField1_ |= 16;
            onChanged();
            return this;
        }

        public Builder setSleepTimerStopMode(SleepTimerStopModeProtobuf sleepTimerStopModeProtobuf) {
            sleepTimerStopModeProtobuf.getClass();
            this.bitField1_ |= 8;
            this.sleepTimerStopMode_ = sleepTimerStopModeProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setSleepTimerTime(double d10) {
            this.sleepTimerTime_ = d10;
            this.bitField1_ |= 4;
            onChanged();
            return this;
        }

        public Builder setSupportedCustomQueueIdentifier(int i10, String str) {
            str.getClass();
            ensureSupportedCustomQueueIdentifierIsMutable();
            this.supportedCustomQueueIdentifier_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setSupportedInsertionPositions(int i10, int i11) {
            ensureSupportedInsertionPositionsIsMutable();
            J j10 = (J) this.supportedInsertionPositions_;
            j10.d();
            j10.f(i10);
            int[] iArr = j10.f55767b;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackQueueTypes(int i10, int i11) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            J j10 = (J) this.supportedPlaybackQueueTypes_;
            j10.d();
            j10.f(i10);
            int[] iArr = j10.f55767b;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, preloadedPlaybackSessionInfo);
                return this;
            }
            preloadedPlaybackSessionInfo.getClass();
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            this.supportedPlaybackSessionIdentifiers_.set(i10, preloadedPlaybackSessionInfo);
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackSessionTypes(int i10, String str) {
            str.getClass();
            ensureSupportedPlaybackSessionTypesIsMutable();
            this.supportedPlaybackSessionTypes_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setSupportedQueueEndActions(int i10, QueueEndActionProtobuf queueEndActionProtobuf) {
            queueEndActionProtobuf.getClass();
            ensureSupportedQueueEndActionsIsMutable();
            this.supportedQueueEndActions_.set(i10, Integer.valueOf(queueEndActionProtobuf.getNumber()));
            onChanged();
            return this;
        }

        public Builder setSupportedRate(int i10, float f10) {
            ensureSupportedRateIsMutable();
            F f11 = (F) this.supportedRate_;
            f11.d();
            f11.f(i10);
            float[] fArr = f11.f55672b;
            float f12 = fArr[i10];
            fArr[i10] = f10;
            onChanged();
            return this;
        }

        public Builder setTailInsertionContentItemID(String str) {
            str.getClass();
            this.tailInsertionContentItemID_ = str;
            this.bitField1_ |= 32;
            onChanged();
            return this;
        }

        public Builder setTailInsertionContentItemIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.tailInsertionContentItemID_ = abstractC4890h;
            this.bitField1_ |= 32;
            onChanged();
            return this;
        }

        public Builder setUpNextItemCount(int i10) {
            this.upNextItemCount_ = i10;
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setVocalsControlActive(boolean z10) {
            this.vocalsControlActive_ = z10;
            this.bitField0_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setVocalsControlContinuous(boolean z10) {
            this.vocalsControlContinuous_ = z10;
            this.bitField1_ |= 2;
            onChanged();
            return this;
        }

        public Builder setVocalsControlLevel(float f10) {
            this.vocalsControlLevel_ = f10;
            this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setVocalsControlMaxLevel(float f10) {
            this.vocalsControlMaxLevel_ = f10;
            this.bitField0_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setVocalsControlMinLevel(float f10) {
            this.vocalsControlMinLevel_ = f10;
            this.bitField1_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public w0 getCurrentPlaybackSessionTypesList() {
            return this.currentPlaybackSessionTypes_.o();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public w0 getSupportedCustomQueueIdentifierList() {
            return this.supportedCustomQueueIdentifier_.o();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public w0 getSupportedPlaybackSessionTypesList() {
            return this.supportedPlaybackSessionTypes_.o();
        }

        private Builder() {
            this.command_ = 0;
            this.preferredInterval_ = I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.supportedRate_ = I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.supportedPlaybackQueueTypes_ = I.emptyIntList();
            P p8 = P.f55801c;
            this.supportedCustomQueueIdentifier_ = p8;
            this.supportedInsertionPositions_ = I.emptyIntList();
            this.supportedPlaybackSessionTypes_ = p8;
            this.currentPlaybackSessionTypes_ = p8;
            this.playbackSessionIdentifier_ = "";
            this.currentQueueEndAction_ = 0;
            List list = Collections.EMPTY_LIST;
            this.supportedQueueEndActions_ = list;
            this.disabledReason_ = 0;
            this.supportedPlaybackSessionIdentifiers_ = list;
            this.sleepTimerStopMode_ = 0;
            this.tailInsertionContentItemID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public CommandInfoProtobuf build() {
            CommandInfoProtobuf commandInfoProtobufBuildPartial = buildPartial();
            if (commandInfoProtobufBuildPartial.isInitialized()) {
                return commandInfoProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) commandInfoProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public CommandInfoProtobuf buildPartial() {
            CommandInfoProtobuf commandInfoProtobuf = new CommandInfoProtobuf(this);
            buildPartialRepeatedFields(commandInfoProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(commandInfoProtobuf);
            }
            if (this.bitField1_ != 0) {
                buildPartial1(commandInfoProtobuf);
            }
            onBuilt();
            return commandInfoProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public CommandInfoProtobuf getDefaultInstanceForType() {
            return CommandInfoProtobuf.getDefaultInstance();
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

        public PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder(int i10) {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().c(i10, PreloadedPlaybackSessionInfo.getDefaultInstance());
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
            this.command_ = 0;
            this.enabled_ = false;
            this.active_ = false;
            this.preferredInterval_ = I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.minimumRating_ = 0.0f;
            this.maximumRating_ = 0.0f;
            this.supportedRate_ = I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.presentationStyle_ = 0;
            this.skipInterval_ = 0;
            this.numAvailableSkips_ = 0;
            this.skipFrequency_ = 0;
            this.canScrub_ = 0;
            this.supportedPlaybackQueueTypes_ = I.emptyIntList();
            P p8 = P.f55801c;
            this.supportedCustomQueueIdentifier_ = p8;
            this.bitField0_ &= -131073;
            this.supportedInsertionPositions_ = I.emptyIntList();
            this.upNextItemCount_ = 0;
            this.preferredPlaybackRate_ = 0.0f;
            this.supportedPlaybackSessionTypes_ = p8;
            int i10 = this.bitField0_;
            this.currentPlaybackSessionTypes_ = p8;
            this.bitField0_ = (-6291457) & i10;
            this.playbackSessionIdentifier_ = "";
            this.currentQueueEndAction_ = 0;
            List list = Collections.EMPTY_LIST;
            this.supportedQueueEndActions_ = list;
            this.bitField0_ = i10 & (-39845889);
            this.disabledReason_ = 0;
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var == null) {
                this.supportedPlaybackSessionIdentifiers_ = list;
            } else {
                this.supportedPlaybackSessionIdentifiers_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -134217729;
            this.proactiveCommandOptions_ = null;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.proactiveCommandOptionsBuilder_ = null;
            }
            this.vocalsControlActive_ = false;
            this.vocalsControlLevel_ = 0.0f;
            this.vocalsControlMaxLevel_ = 0.0f;
            this.vocalsControlMinLevel_ = 0.0f;
            this.vocalsControlContinuous_ = false;
            this.sleepTimerTime_ = 0.0d;
            this.sleepTimerStopMode_ = 0;
            this.sleepTimerFireDate_ = 0.0d;
            this.tailInsertionContentItemID_ = "";
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var == null) {
                preloadedPlaybackSessionInfo.getClass();
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(i10, preloadedPlaybackSessionInfo);
                onChanged();
                return this;
            }
            z0Var.e(i10, preloadedPlaybackSessionInfo);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof CommandInfoProtobuf) {
                return mergeFrom((CommandInfoProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setProactiveCommandOptions(CommandOptionsProtobuf.Builder builder) {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.proactiveCommandOptionsBuilder_;
            if (c10 == null) {
                this.proactiveCommandOptions_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo.Builder builder) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(CommandInfoProtobuf commandInfoProtobuf) {
            if (commandInfoProtobuf == CommandInfoProtobuf.getDefaultInstance()) {
                return this;
            }
            if (commandInfoProtobuf.hasCommand()) {
                setCommand(commandInfoProtobuf.getCommand());
            }
            if (commandInfoProtobuf.hasEnabled()) {
                setEnabled(commandInfoProtobuf.getEnabled());
            }
            if (commandInfoProtobuf.hasActive()) {
                setActive(commandInfoProtobuf.getActive());
            }
            if (!commandInfoProtobuf.preferredInterval_.isEmpty()) {
                if (this.preferredInterval_.isEmpty()) {
                    this.preferredInterval_ = commandInfoProtobuf.preferredInterval_;
                    this.bitField0_ &= -9;
                } else {
                    ensurePreferredIntervalIsMutable();
                    this.preferredInterval_.addAll(commandInfoProtobuf.preferredInterval_);
                }
                onChanged();
            }
            if (commandInfoProtobuf.hasLocalizedTitle()) {
                this.localizedTitle_ = commandInfoProtobuf.localizedTitle_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (commandInfoProtobuf.hasLocalizedShortTitle()) {
                this.localizedShortTitle_ = commandInfoProtobuf.localizedShortTitle_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (commandInfoProtobuf.hasMinimumRating()) {
                setMinimumRating(commandInfoProtobuf.getMinimumRating());
            }
            if (commandInfoProtobuf.hasMaximumRating()) {
                setMaximumRating(commandInfoProtobuf.getMaximumRating());
            }
            if (!commandInfoProtobuf.supportedRate_.isEmpty()) {
                if (this.supportedRate_.isEmpty()) {
                    this.supportedRate_ = commandInfoProtobuf.supportedRate_;
                    this.bitField0_ &= -257;
                } else {
                    ensureSupportedRateIsMutable();
                    this.supportedRate_.addAll(commandInfoProtobuf.supportedRate_);
                }
                onChanged();
            }
            if (commandInfoProtobuf.hasRepeatMode()) {
                setRepeatMode(commandInfoProtobuf.getRepeatMode());
            }
            if (commandInfoProtobuf.hasShuffleMode()) {
                setShuffleMode(commandInfoProtobuf.getShuffleMode());
            }
            if (commandInfoProtobuf.hasPresentationStyle()) {
                setPresentationStyle(commandInfoProtobuf.getPresentationStyle());
            }
            if (commandInfoProtobuf.hasSkipInterval()) {
                setSkipInterval(commandInfoProtobuf.getSkipInterval());
            }
            if (commandInfoProtobuf.hasNumAvailableSkips()) {
                setNumAvailableSkips(commandInfoProtobuf.getNumAvailableSkips());
            }
            if (commandInfoProtobuf.hasSkipFrequency()) {
                setSkipFrequency(commandInfoProtobuf.getSkipFrequency());
            }
            if (commandInfoProtobuf.hasCanScrub()) {
                setCanScrub(commandInfoProtobuf.getCanScrub());
            }
            if (!commandInfoProtobuf.supportedPlaybackQueueTypes_.isEmpty()) {
                if (this.supportedPlaybackQueueTypes_.isEmpty()) {
                    this.supportedPlaybackQueueTypes_ = commandInfoProtobuf.supportedPlaybackQueueTypes_;
                    this.bitField0_ &= -65537;
                } else {
                    ensureSupportedPlaybackQueueTypesIsMutable();
                    this.supportedPlaybackQueueTypes_.addAll(commandInfoProtobuf.supportedPlaybackQueueTypes_);
                }
                onChanged();
            }
            if (!commandInfoProtobuf.supportedCustomQueueIdentifier_.isEmpty()) {
                if (this.supportedCustomQueueIdentifier_.isEmpty()) {
                    this.supportedCustomQueueIdentifier_ = commandInfoProtobuf.supportedCustomQueueIdentifier_;
                    this.bitField0_ &= -131073;
                } else {
                    ensureSupportedCustomQueueIdentifierIsMutable();
                    this.supportedCustomQueueIdentifier_.addAll(commandInfoProtobuf.supportedCustomQueueIdentifier_);
                }
                onChanged();
            }
            if (!commandInfoProtobuf.supportedInsertionPositions_.isEmpty()) {
                if (this.supportedInsertionPositions_.isEmpty()) {
                    this.supportedInsertionPositions_ = commandInfoProtobuf.supportedInsertionPositions_;
                    this.bitField0_ &= -262145;
                } else {
                    ensureSupportedInsertionPositionsIsMutable();
                    this.supportedInsertionPositions_.addAll(commandInfoProtobuf.supportedInsertionPositions_);
                }
                onChanged();
            }
            if (commandInfoProtobuf.hasUpNextItemCount()) {
                setUpNextItemCount(commandInfoProtobuf.getUpNextItemCount());
            }
            if (commandInfoProtobuf.hasPreferredPlaybackRate()) {
                setPreferredPlaybackRate(commandInfoProtobuf.getPreferredPlaybackRate());
            }
            if (!commandInfoProtobuf.supportedPlaybackSessionTypes_.isEmpty()) {
                if (this.supportedPlaybackSessionTypes_.isEmpty()) {
                    this.supportedPlaybackSessionTypes_ = commandInfoProtobuf.supportedPlaybackSessionTypes_;
                    this.bitField0_ &= -2097153;
                } else {
                    ensureSupportedPlaybackSessionTypesIsMutable();
                    this.supportedPlaybackSessionTypes_.addAll(commandInfoProtobuf.supportedPlaybackSessionTypes_);
                }
                onChanged();
            }
            if (!commandInfoProtobuf.currentPlaybackSessionTypes_.isEmpty()) {
                if (this.currentPlaybackSessionTypes_.isEmpty()) {
                    this.currentPlaybackSessionTypes_ = commandInfoProtobuf.currentPlaybackSessionTypes_;
                    this.bitField0_ &= -4194305;
                } else {
                    ensureCurrentPlaybackSessionTypesIsMutable();
                    this.currentPlaybackSessionTypes_.addAll(commandInfoProtobuf.currentPlaybackSessionTypes_);
                }
                onChanged();
            }
            if (commandInfoProtobuf.hasPlaybackSessionIdentifier()) {
                this.playbackSessionIdentifier_ = commandInfoProtobuf.playbackSessionIdentifier_;
                this.bitField0_ |= 8388608;
                onChanged();
            }
            if (commandInfoProtobuf.hasCurrentQueueEndAction()) {
                setCurrentQueueEndAction(commandInfoProtobuf.getCurrentQueueEndAction());
            }
            if (!commandInfoProtobuf.supportedQueueEndActions_.isEmpty()) {
                if (this.supportedQueueEndActions_.isEmpty()) {
                    this.supportedQueueEndActions_ = commandInfoProtobuf.supportedQueueEndActions_;
                    this.bitField0_ &= -33554433;
                } else {
                    ensureSupportedQueueEndActionsIsMutable();
                    this.supportedQueueEndActions_.addAll(commandInfoProtobuf.supportedQueueEndActions_);
                }
                onChanged();
            }
            if (commandInfoProtobuf.hasDisabledReason()) {
                setDisabledReason(commandInfoProtobuf.getDisabledReason());
            }
            if (this.supportedPlaybackSessionIdentifiersBuilder_ == null) {
                if (!commandInfoProtobuf.supportedPlaybackSessionIdentifiers_.isEmpty()) {
                    if (this.supportedPlaybackSessionIdentifiers_.isEmpty()) {
                        this.supportedPlaybackSessionIdentifiers_ = commandInfoProtobuf.supportedPlaybackSessionIdentifiers_;
                        this.bitField0_ &= -134217729;
                    } else {
                        ensureSupportedPlaybackSessionIdentifiersIsMutable();
                        this.supportedPlaybackSessionIdentifiers_.addAll(commandInfoProtobuf.supportedPlaybackSessionIdentifiers_);
                    }
                    onChanged();
                }
            } else if (!commandInfoProtobuf.supportedPlaybackSessionIdentifiers_.isEmpty()) {
                if (!this.supportedPlaybackSessionIdentifiersBuilder_.f56488b.isEmpty()) {
                    this.supportedPlaybackSessionIdentifiersBuilder_.b(commandInfoProtobuf.supportedPlaybackSessionIdentifiers_);
                } else {
                    this.supportedPlaybackSessionIdentifiersBuilder_.f56487a = null;
                    this.supportedPlaybackSessionIdentifiersBuilder_ = null;
                    this.supportedPlaybackSessionIdentifiers_ = commandInfoProtobuf.supportedPlaybackSessionIdentifiers_;
                    this.bitField0_ &= -134217729;
                    this.supportedPlaybackSessionIdentifiersBuilder_ = I.alwaysUseFieldBuilders ? getSupportedPlaybackSessionIdentifiersFieldBuilder() : null;
                }
            }
            if (commandInfoProtobuf.hasProactiveCommandOptions()) {
                mergeProactiveCommandOptions(commandInfoProtobuf.getProactiveCommandOptions());
            }
            if (commandInfoProtobuf.hasVocalsControlActive()) {
                setVocalsControlActive(commandInfoProtobuf.getVocalsControlActive());
            }
            if (commandInfoProtobuf.hasVocalsControlLevel()) {
                setVocalsControlLevel(commandInfoProtobuf.getVocalsControlLevel());
            }
            if (commandInfoProtobuf.hasVocalsControlMaxLevel()) {
                setVocalsControlMaxLevel(commandInfoProtobuf.getVocalsControlMaxLevel());
            }
            if (commandInfoProtobuf.hasVocalsControlMinLevel()) {
                setVocalsControlMinLevel(commandInfoProtobuf.getVocalsControlMinLevel());
            }
            if (commandInfoProtobuf.hasVocalsControlContinuous()) {
                setVocalsControlContinuous(commandInfoProtobuf.getVocalsControlContinuous());
            }
            if (commandInfoProtobuf.hasSleepTimerTime()) {
                setSleepTimerTime(commandInfoProtobuf.getSleepTimerTime());
            }
            if (commandInfoProtobuf.hasSleepTimerStopMode()) {
                setSleepTimerStopMode(commandInfoProtobuf.getSleepTimerStopMode());
            }
            if (commandInfoProtobuf.hasSleepTimerFireDate()) {
                setSleepTimerFireDate(commandInfoProtobuf.getSleepTimerFireDate());
            }
            if (commandInfoProtobuf.hasTailInsertionContentItemID()) {
                this.tailInsertionContentItemID_ = commandInfoProtobuf.tailInsertionContentItemID_;
                this.bitField1_ |= 32;
                onChanged();
            }
            mo30mergeUnknownFields(commandInfoProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(PreloadedPlaybackSessionInfo.Builder builder) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo.Builder builder) {
            z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (z0Var == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.command_ = 0;
            this.preferredInterval_ = I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.supportedRate_ = I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.supportedPlaybackQueueTypes_ = I.emptyIntList();
            P p8 = P.f55801c;
            this.supportedCustomQueueIdentifier_ = p8;
            this.supportedInsertionPositions_ = I.emptyIntList();
            this.supportedPlaybackSessionTypes_ = p8;
            this.currentPlaybackSessionTypes_ = p8;
            this.playbackSessionIdentifier_ = "";
            this.currentQueueEndAction_ = 0;
            List list = Collections.EMPTY_LIST;
            this.supportedQueueEndActions_ = list;
            this.disabledReason_ = 0;
            this.supportedPlaybackSessionIdentifiers_ = list;
            this.sleepTimerStopMode_ = 0;
            this.tailInsertionContentItemID_ = "";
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
                            case 8:
                                int iO = abstractC4892i.o();
                                if (CommandProtobuf.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.command_ = iO;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 16:
                                this.enabled_ = abstractC4892i.l();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.active_ = abstractC4892i.l();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                double dN = abstractC4892i.n();
                                ensurePreferredIntervalIsMutable();
                                ((r) this.preferredInterval_).e(dN);
                                continue;
                            case 34:
                                int iK = abstractC4892i.k(abstractC4892i.x());
                                ensurePreferredIntervalIsMutable();
                                while (abstractC4892i.e() > 0) {
                                    ((r) this.preferredInterval_).e(abstractC4892i.n());
                                }
                                abstractC4892i.j(iK);
                                continue;
                            case 42:
                                this.localizedTitle_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                                continue;
                            case 53:
                                this.minimumRating_ = abstractC4892i.r();
                                this.bitField0_ |= 64;
                                continue;
                            case 61:
                                this.maximumRating_ = abstractC4892i.r();
                                this.bitField0_ |= 128;
                                continue;
                            case 66:
                                int iK2 = abstractC4892i.k(abstractC4892i.x());
                                ensureSupportedRateIsMutable();
                                while (abstractC4892i.e() > 0) {
                                    ((F) this.supportedRate_).e(abstractC4892i.r());
                                }
                                abstractC4892i.j(iK2);
                                continue;
                            case 69:
                                float fR = abstractC4892i.r();
                                ensureSupportedRateIsMutable();
                                ((F) this.supportedRate_).e(fR);
                                continue;
                            case 74:
                                this.localizedShortTitle_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
                                continue;
                            case 80:
                                int iO2 = abstractC4892i.o();
                                if (RepeatModeProtobuf.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(10, iO2);
                                } else {
                                    this.repeatMode_ = iO2;
                                    this.bitField0_ |= 512;
                                    continue;
                                }
                                break;
                            case 88:
                                int iO3 = abstractC4892i.o();
                                if (ShuffleModeProtobuf.forNumber(iO3) == null) {
                                    mergeUnknownVarintField(11, iO3);
                                } else {
                                    this.shuffleMode_ = iO3;
                                    this.bitField0_ |= 1024;
                                    continue;
                                }
                                break;
                            case 96:
                                this.presentationStyle_ = abstractC4892i.t();
                                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.skipInterval_ = abstractC4892i.t();
                                this.bitField0_ |= 4096;
                                continue;
                            case 112:
                                this.numAvailableSkips_ = abstractC4892i.t();
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 120:
                                this.skipFrequency_ = abstractC4892i.t();
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 128:
                                this.canScrub_ = abstractC4892i.t();
                                this.bitField0_ |= 32768;
                                continue;
                            case BR.explanation /* 136 */:
                                int iT = abstractC4892i.t();
                                ensureSupportedPlaybackQueueTypesIsMutable();
                                ((J) this.supportedPlaybackQueueTypes_).e(iT);
                                continue;
                            case 138:
                                int iK3 = abstractC4892i.k(abstractC4892i.x());
                                ensureSupportedPlaybackQueueTypesIsMutable();
                                while (abstractC4892i.e() > 0) {
                                    ((J) this.supportedPlaybackQueueTypes_).e(abstractC4892i.t());
                                }
                                abstractC4892i.j(iK3);
                                continue;
                            case BR.footnote /* 146 */:
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureSupportedCustomQueueIdentifierIsMutable();
                                this.supportedCustomQueueIdentifier_.G(c0647hM);
                                continue;
                            case BR.genre /* 152 */:
                                int iT2 = abstractC4892i.t();
                                ensureSupportedInsertionPositionsIsMutable();
                                ((J) this.supportedInsertionPositions_).e(iT2);
                                continue;
                            case BR.hasArtistLink /* 154 */:
                                int iK4 = abstractC4892i.k(abstractC4892i.x());
                                ensureSupportedInsertionPositionsIsMutable();
                                while (abstractC4892i.e() > 0) {
                                    ((J) this.supportedInsertionPositions_).e(abstractC4892i.t());
                                }
                                abstractC4892i.j(iK4);
                                continue;
                            case BR.hideDescription /* 168 */:
                                this.upNextItemCount_ = abstractC4892i.t();
                                this.bitField0_ |= 524288;
                                continue;
                            case BR.horizontalMarginOverride /* 181 */:
                                this.preferredPlaybackRate_ = abstractC4892i.r();
                                this.bitField0_ |= 1048576;
                                continue;
                            case BR.imageAspectRatio /* 186 */:
                                AbstractC4890h.C0647h c0647hM2 = abstractC4892i.m();
                                ensureSupportedPlaybackSessionTypesIsMutable();
                                this.supportedPlaybackSessionTypes_.G(c0647hM2);
                                continue;
                            case BR.impressionIds /* 194 */:
                                AbstractC4890h.C0647h c0647hM3 = abstractC4892i.m();
                                ensureCurrentPlaybackSessionTypesIsMutable();
                                this.currentPlaybackSessionTypes_.G(c0647hM3);
                                continue;
                            case BR.isActionDisabled /* 202 */:
                                this.playbackSessionIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 8388608;
                                continue;
                            case BR.isButtonEnabled /* 208 */:
                                int iO4 = abstractC4892i.o();
                                if (QueueEndActionProtobuf.forNumber(iO4) == null) {
                                    mergeUnknownVarintField(26, iO4);
                                } else {
                                    this.currentQueueEndAction_ = iO4;
                                    this.bitField0_ |= 16777216;
                                    continue;
                                }
                                break;
                            case BR.isDigitalMaster /* 216 */:
                                int iO5 = abstractC4892i.o();
                                if (QueueEndActionProtobuf.forNumber(iO5) == null) {
                                    mergeUnknownVarintField(27, iO5);
                                } else {
                                    ensureSupportedQueueEndActionsIsMutable();
                                    this.supportedQueueEndActions_.add(Integer.valueOf(iO5));
                                    continue;
                                }
                                break;
                            case BR.isDownloading /* 218 */:
                                int iK5 = abstractC4892i.k(abstractC4892i.x());
                                while (abstractC4892i.e() > 0) {
                                    int iO6 = abstractC4892i.o();
                                    if (QueueEndActionProtobuf.forNumber(iO6) == null) {
                                        mergeUnknownVarintField(27, iO6);
                                    } else {
                                        ensureSupportedQueueEndActionsIsMutable();
                                        this.supportedQueueEndActions_.add(Integer.valueOf(iO6));
                                    }
                                }
                                abstractC4892i.j(iK5);
                                continue;
                            case 224:
                                int iO7 = abstractC4892i.o();
                                if (DisabledReasonProtobuf.forNumber(iO7) == null) {
                                    mergeUnknownVarintField(28, iO7);
                                } else {
                                    this.disabledReason_ = iO7;
                                    this.bitField0_ |= 67108864;
                                    continue;
                                }
                                break;
                            case BR.isLast /* 234 */:
                                PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo = (PreloadedPlaybackSessionInfo) abstractC4892i.v(PreloadedPlaybackSessionInfo.PARSER, c4919x);
                                z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> z0Var = this.supportedPlaybackSessionIdentifiersBuilder_;
                                if (z0Var == null) {
                                    ensureSupportedPlaybackSessionIdentifiersIsMutable();
                                    this.supportedPlaybackSessionIdentifiers_.add(preloadedPlaybackSessionInfo);
                                } else {
                                    z0Var.f(preloadedPlaybackSessionInfo);
                                    continue;
                                }
                                break;
                            case BR.isPiP /* 242 */:
                                abstractC4892i.w(getProactiveCommandOptionsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 268435456;
                                continue;
                            case BR.isProfileEditMode /* 248 */:
                                this.vocalsControlActive_ = abstractC4892i.l();
                                this.bitField0_ |= 536870912;
                                continue;
                            case BR.isTitleVisible /* 261 */:
                                this.vocalsControlLevel_ = abstractC4892i.r();
                                this.bitField0_ |= C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case BR.likeCount /* 269 */:
                                this.vocalsControlMaxLevel_ = abstractC4892i.r();
                                this.bitField0_ |= Integer.MIN_VALUE;
                                continue;
                            case BR.loading /* 277 */:
                                this.vocalsControlMinLevel_ = abstractC4892i.r();
                                this.bitField1_ |= 1;
                                continue;
                            case BR.margin /* 280 */:
                                this.vocalsControlContinuous_ = abstractC4892i.l();
                                this.bitField1_ |= 2;
                                continue;
                            case BR.menuIcon /* 289 */:
                                this.sleepTimerTime_ = abstractC4892i.n();
                                this.bitField1_ |= 4;
                                continue;
                            case BR.normalScale /* 304 */:
                                int iO8 = abstractC4892i.o();
                                if (SleepTimerStopModeProtobuf.forNumber(iO8) == null) {
                                    mergeUnknownVarintField(38, iO8);
                                } else {
                                    this.sleepTimerStopMode_ = iO8;
                                    this.bitField1_ |= 8;
                                    continue;
                                }
                                break;
                            case BR.outOfSync /* 313 */:
                                this.sleepTimerFireDate_ = abstractC4892i.n();
                                this.bitField1_ |= 16;
                                continue;
                            case 322:
                                this.tailInsertionContentItemID_ = abstractC4892i.m();
                                this.bitField1_ |= 32;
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

    public /* synthetic */ CommandInfoProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static CommandInfoProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CommandInfoProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CommandInfoProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CommandInfoProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<CommandInfoProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommandInfoProtobuf)) {
            return super.equals(obj);
        }
        CommandInfoProtobuf commandInfoProtobuf = (CommandInfoProtobuf) obj;
        if (hasCommand() != commandInfoProtobuf.hasCommand()) {
            return false;
        }
        if ((hasCommand() && this.command_ != commandInfoProtobuf.command_) || hasEnabled() != commandInfoProtobuf.hasEnabled()) {
            return false;
        }
        if ((hasEnabled() && getEnabled() != commandInfoProtobuf.getEnabled()) || hasActive() != commandInfoProtobuf.hasActive()) {
            return false;
        }
        if ((hasActive() && getActive() != commandInfoProtobuf.getActive()) || !getPreferredIntervalList().equals(commandInfoProtobuf.getPreferredIntervalList()) || hasLocalizedTitle() != commandInfoProtobuf.hasLocalizedTitle()) {
            return false;
        }
        if ((hasLocalizedTitle() && !getLocalizedTitle().equals(commandInfoProtobuf.getLocalizedTitle())) || hasLocalizedShortTitle() != commandInfoProtobuf.hasLocalizedShortTitle()) {
            return false;
        }
        if ((hasLocalizedShortTitle() && !getLocalizedShortTitle().equals(commandInfoProtobuf.getLocalizedShortTitle())) || hasMinimumRating() != commandInfoProtobuf.hasMinimumRating()) {
            return false;
        }
        if ((hasMinimumRating() && Float.floatToIntBits(getMinimumRating()) != Float.floatToIntBits(commandInfoProtobuf.getMinimumRating())) || hasMaximumRating() != commandInfoProtobuf.hasMaximumRating()) {
            return false;
        }
        if ((hasMaximumRating() && Float.floatToIntBits(getMaximumRating()) != Float.floatToIntBits(commandInfoProtobuf.getMaximumRating())) || !getSupportedRateList().equals(commandInfoProtobuf.getSupportedRateList()) || hasRepeatMode() != commandInfoProtobuf.hasRepeatMode()) {
            return false;
        }
        if ((hasRepeatMode() && this.repeatMode_ != commandInfoProtobuf.repeatMode_) || hasShuffleMode() != commandInfoProtobuf.hasShuffleMode()) {
            return false;
        }
        if ((hasShuffleMode() && this.shuffleMode_ != commandInfoProtobuf.shuffleMode_) || hasPresentationStyle() != commandInfoProtobuf.hasPresentationStyle()) {
            return false;
        }
        if ((hasPresentationStyle() && getPresentationStyle() != commandInfoProtobuf.getPresentationStyle()) || hasSkipInterval() != commandInfoProtobuf.hasSkipInterval()) {
            return false;
        }
        if ((hasSkipInterval() && getSkipInterval() != commandInfoProtobuf.getSkipInterval()) || hasNumAvailableSkips() != commandInfoProtobuf.hasNumAvailableSkips()) {
            return false;
        }
        if ((hasNumAvailableSkips() && getNumAvailableSkips() != commandInfoProtobuf.getNumAvailableSkips()) || hasSkipFrequency() != commandInfoProtobuf.hasSkipFrequency()) {
            return false;
        }
        if ((hasSkipFrequency() && getSkipFrequency() != commandInfoProtobuf.getSkipFrequency()) || hasCanScrub() != commandInfoProtobuf.hasCanScrub()) {
            return false;
        }
        if ((hasCanScrub() && getCanScrub() != commandInfoProtobuf.getCanScrub()) || !getSupportedPlaybackQueueTypesList().equals(commandInfoProtobuf.getSupportedPlaybackQueueTypesList()) || !getSupportedCustomQueueIdentifierList().equals(commandInfoProtobuf.getSupportedCustomQueueIdentifierList()) || !getSupportedInsertionPositionsList().equals(commandInfoProtobuf.getSupportedInsertionPositionsList()) || hasUpNextItemCount() != commandInfoProtobuf.hasUpNextItemCount()) {
            return false;
        }
        if ((hasUpNextItemCount() && getUpNextItemCount() != commandInfoProtobuf.getUpNextItemCount()) || hasPreferredPlaybackRate() != commandInfoProtobuf.hasPreferredPlaybackRate()) {
            return false;
        }
        if ((hasPreferredPlaybackRate() && Float.floatToIntBits(getPreferredPlaybackRate()) != Float.floatToIntBits(commandInfoProtobuf.getPreferredPlaybackRate())) || !getSupportedPlaybackSessionTypesList().equals(commandInfoProtobuf.getSupportedPlaybackSessionTypesList()) || !getCurrentPlaybackSessionTypesList().equals(commandInfoProtobuf.getCurrentPlaybackSessionTypesList()) || hasPlaybackSessionIdentifier() != commandInfoProtobuf.hasPlaybackSessionIdentifier()) {
            return false;
        }
        if ((hasPlaybackSessionIdentifier() && !getPlaybackSessionIdentifier().equals(commandInfoProtobuf.getPlaybackSessionIdentifier())) || hasCurrentQueueEndAction() != commandInfoProtobuf.hasCurrentQueueEndAction()) {
            return false;
        }
        if ((hasCurrentQueueEndAction() && this.currentQueueEndAction_ != commandInfoProtobuf.currentQueueEndAction_) || !this.supportedQueueEndActions_.equals(commandInfoProtobuf.supportedQueueEndActions_) || hasDisabledReason() != commandInfoProtobuf.hasDisabledReason()) {
            return false;
        }
        if ((hasDisabledReason() && this.disabledReason_ != commandInfoProtobuf.disabledReason_) || !getSupportedPlaybackSessionIdentifiersList().equals(commandInfoProtobuf.getSupportedPlaybackSessionIdentifiersList()) || hasProactiveCommandOptions() != commandInfoProtobuf.hasProactiveCommandOptions()) {
            return false;
        }
        if ((hasProactiveCommandOptions() && !getProactiveCommandOptions().equals(commandInfoProtobuf.getProactiveCommandOptions())) || hasVocalsControlActive() != commandInfoProtobuf.hasVocalsControlActive()) {
            return false;
        }
        if ((hasVocalsControlActive() && getVocalsControlActive() != commandInfoProtobuf.getVocalsControlActive()) || hasVocalsControlLevel() != commandInfoProtobuf.hasVocalsControlLevel()) {
            return false;
        }
        if ((hasVocalsControlLevel() && Float.floatToIntBits(getVocalsControlLevel()) != Float.floatToIntBits(commandInfoProtobuf.getVocalsControlLevel())) || hasVocalsControlMaxLevel() != commandInfoProtobuf.hasVocalsControlMaxLevel()) {
            return false;
        }
        if ((hasVocalsControlMaxLevel() && Float.floatToIntBits(getVocalsControlMaxLevel()) != Float.floatToIntBits(commandInfoProtobuf.getVocalsControlMaxLevel())) || hasVocalsControlMinLevel() != commandInfoProtobuf.hasVocalsControlMinLevel()) {
            return false;
        }
        if ((hasVocalsControlMinLevel() && Float.floatToIntBits(getVocalsControlMinLevel()) != Float.floatToIntBits(commandInfoProtobuf.getVocalsControlMinLevel())) || hasVocalsControlContinuous() != commandInfoProtobuf.hasVocalsControlContinuous()) {
            return false;
        }
        if ((hasVocalsControlContinuous() && getVocalsControlContinuous() != commandInfoProtobuf.getVocalsControlContinuous()) || hasSleepTimerTime() != commandInfoProtobuf.hasSleepTimerTime()) {
            return false;
        }
        if ((hasSleepTimerTime() && Double.doubleToLongBits(getSleepTimerTime()) != Double.doubleToLongBits(commandInfoProtobuf.getSleepTimerTime())) || hasSleepTimerStopMode() != commandInfoProtobuf.hasSleepTimerStopMode()) {
            return false;
        }
        if ((hasSleepTimerStopMode() && this.sleepTimerStopMode_ != commandInfoProtobuf.sleepTimerStopMode_) || hasSleepTimerFireDate() != commandInfoProtobuf.hasSleepTimerFireDate()) {
            return false;
        }
        if ((!hasSleepTimerFireDate() || Double.doubleToLongBits(getSleepTimerFireDate()) == Double.doubleToLongBits(commandInfoProtobuf.getSleepTimerFireDate())) && hasTailInsertionContentItemID() == commandInfoProtobuf.hasTailInsertionContentItemID()) {
            return (!hasTailInsertionContentItemID() || getTailInsertionContentItemID().equals(commandInfoProtobuf.getTailInsertionContentItemID())) && getUnknownFields().equals(commandInfoProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getActive() {
        return this.active_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getCanScrub() {
        return this.canScrub_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public CommandProtobuf getCommand() {
        CommandProtobuf commandProtobufForNumber = CommandProtobuf.forNumber(this.command_);
        return commandProtobufForNumber == null ? CommandProtobuf.CommandProtobuf_Unknown : commandProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getCurrentPlaybackSessionTypes(int i10) {
        return this.currentPlaybackSessionTypes_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getCurrentPlaybackSessionTypesBytes(int i10) {
        return this.currentPlaybackSessionTypes_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getCurrentPlaybackSessionTypesCount() {
        return this.currentPlaybackSessionTypes_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public QueueEndActionProtobuf getCurrentQueueEndAction() {
        QueueEndActionProtobuf queueEndActionProtobufForNumber = QueueEndActionProtobuf.forNumber(this.currentQueueEndAction_);
        return queueEndActionProtobufForNumber == null ? QueueEndActionProtobuf.Clear : queueEndActionProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public DisabledReasonProtobuf getDisabledReason() {
        DisabledReasonProtobuf disabledReasonProtobufForNumber = DisabledReasonProtobuf.forNumber(this.disabledReason_);
        return disabledReasonProtobufForNumber == null ? DisabledReasonProtobuf.Unknown : disabledReasonProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getEnabled() {
        return this.enabled_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getLocalizedShortTitle() {
        Object obj = this.localizedShortTitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedShortTitle_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getLocalizedShortTitleBytes() {
        Object obj = this.localizedShortTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedShortTitle_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getLocalizedTitle() {
        Object obj = this.localizedTitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedTitle_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getLocalizedTitleBytes() {
        Object obj = this.localizedTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedTitle_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getMaximumRating() {
        return this.maximumRating_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getMinimumRating() {
        return this.minimumRating_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getNumAvailableSkips() {
        return this.numAvailableSkips_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<CommandInfoProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getPlaybackSessionIdentifier() {
        Object obj = this.playbackSessionIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playbackSessionIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getPlaybackSessionIdentifierBytes() {
        Object obj = this.playbackSessionIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackSessionIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getPreferredInterval(int i10) {
        r rVar = (r) this.preferredInterval_;
        rVar.f(i10);
        return rVar.f56453b[i10];
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getPreferredIntervalCount() {
        return this.preferredInterval_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<Double> getPreferredIntervalList() {
        return this.preferredInterval_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getPreferredPlaybackRate() {
        return this.preferredPlaybackRate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getPresentationStyle() {
        return this.presentationStyle_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public CommandOptionsProtobuf getProactiveCommandOptions() {
        CommandOptionsProtobuf commandOptionsProtobuf = this.proactiveCommandOptions_;
        return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder() {
        CommandOptionsProtobuf commandOptionsProtobuf = this.proactiveCommandOptions_;
        return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public RepeatModeProtobuf getRepeatMode() {
        RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
        return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.command_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.b(3);
        }
        int size = getPreferredIntervalList().size() + (getPreferredIntervalList().size() * 8) + iF;
        if ((this.bitField0_ & 8) != 0) {
            size += I.computeStringSize(5, this.localizedTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            size += AbstractC4896k.i(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            size += AbstractC4896k.i(7);
        }
        int size2 = getSupportedRateList().size() + (getSupportedRateList().size() * 4) + size;
        if ((this.bitField0_ & 16) != 0) {
            size2 += I.computeStringSize(9, this.localizedShortTitle_);
        }
        if ((this.bitField0_ & 128) != 0) {
            size2 += AbstractC4896k.f(10, this.repeatMode_);
        }
        if ((this.bitField0_ & 256) != 0) {
            size2 += AbstractC4896k.f(11, this.shuffleMode_);
        }
        if ((this.bitField0_ & 512) != 0) {
            size2 += AbstractC4896k.k(12, this.presentationStyle_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            size2 += AbstractC4896k.k(13, this.skipInterval_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            size2 += AbstractC4896k.k(14, this.numAvailableSkips_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            size2 += AbstractC4896k.k(15, this.skipFrequency_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            size2 += AbstractC4896k.k(16, this.canScrub_);
        }
        int iL = 0;
        for (int i11 = 0; i11 < this.supportedPlaybackQueueTypes_.size(); i11++) {
            iL += AbstractC4896k.l(((J) this.supportedPlaybackQueueTypes_).g(i11));
        }
        int size3 = (getSupportedPlaybackQueueTypesList().size() * 2) + size2 + iL;
        int iComputeStringSizeNoTag = 0;
        for (int i12 = 0; i12 < this.supportedCustomQueueIdentifier_.size(); i12++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.supportedCustomQueueIdentifier_.C(i12));
        }
        int size4 = (getSupportedCustomQueueIdentifierList().size() * 2) + size3 + iComputeStringSizeNoTag;
        int iL2 = 0;
        for (int i13 = 0; i13 < this.supportedInsertionPositions_.size(); i13++) {
            iL2 += AbstractC4896k.l(((J) this.supportedInsertionPositions_).g(i13));
        }
        int size5 = (getSupportedInsertionPositionsList().size() * 2) + size4 + iL2;
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            size5 += AbstractC4896k.k(21, this.upNextItemCount_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            size5 += AbstractC4896k.i(22);
        }
        int iComputeStringSizeNoTag2 = 0;
        for (int i14 = 0; i14 < this.supportedPlaybackSessionTypes_.size(); i14++) {
            iComputeStringSizeNoTag2 += I.computeStringSizeNoTag(this.supportedPlaybackSessionTypes_.C(i14));
        }
        int size6 = (getSupportedPlaybackSessionTypesList().size() * 2) + size5 + iComputeStringSizeNoTag2;
        int iComputeStringSizeNoTag3 = 0;
        for (int i15 = 0; i15 < this.currentPlaybackSessionTypes_.size(); i15++) {
            iComputeStringSizeNoTag3 += I.computeStringSizeNoTag(this.currentPlaybackSessionTypes_.C(i15));
        }
        int size7 = (getCurrentPlaybackSessionTypesList().size() * 2) + size6 + iComputeStringSizeNoTag3;
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            size7 += I.computeStringSize(25, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            size7 += AbstractC4896k.f(26, this.currentQueueEndAction_);
        }
        int iL3 = 0;
        for (int i16 = 0; i16 < this.supportedQueueEndActions_.size(); i16++) {
            iL3 += AbstractC4896k.l(this.supportedQueueEndActions_.get(i16).intValue());
        }
        int size8 = (this.supportedQueueEndActions_.size() * 2) + size7 + iL3;
        if ((this.bitField0_ & 262144) != 0) {
            size8 += AbstractC4896k.f(28, this.disabledReason_);
        }
        for (int i17 = 0; i17 < this.supportedPlaybackSessionIdentifiers_.size(); i17++) {
            size8 += AbstractC4896k.o(29, this.supportedPlaybackSessionIdentifiers_.get(i17));
        }
        if ((this.bitField0_ & 524288) != 0) {
            size8 += AbstractC4896k.o(30, getProactiveCommandOptions());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            size8 += AbstractC4896k.b(31);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            size8 += AbstractC4896k.i(32);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            size8 += AbstractC4896k.i(33);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            size8 += AbstractC4896k.i(34);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            size8 += AbstractC4896k.b(35);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            size8 += AbstractC4896k.e(36);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            size8 += AbstractC4896k.f(38, this.sleepTimerStopMode_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            size8 += AbstractC4896k.e(39);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            size8 += I.computeStringSize(40, this.tailInsertionContentItemID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size8;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public ShuffleModeProtobuf getShuffleMode() {
        ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
        return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSkipFrequency() {
        return this.skipFrequency_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSkipInterval() {
        return this.skipInterval_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getSleepTimerFireDate() {
        return this.sleepTimerFireDate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public SleepTimerStopModeProtobuf getSleepTimerStopMode() {
        SleepTimerStopModeProtobuf sleepTimerStopModeProtobufForNumber = SleepTimerStopModeProtobuf.forNumber(this.sleepTimerStopMode_);
        return sleepTimerStopModeProtobufForNumber == null ? SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off : sleepTimerStopModeProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getSleepTimerTime() {
        return this.sleepTimerTime_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getSupportedCustomQueueIdentifier(int i10) {
        return this.supportedCustomQueueIdentifier_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getSupportedCustomQueueIdentifierBytes(int i10) {
        return this.supportedCustomQueueIdentifier_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedCustomQueueIdentifierCount() {
        return this.supportedCustomQueueIdentifier_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedInsertionPositions(int i10) {
        return ((J) this.supportedInsertionPositions_).g(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedInsertionPositionsCount() {
        return this.supportedInsertionPositions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<Integer> getSupportedInsertionPositionsList() {
        return this.supportedInsertionPositions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackQueueTypes(int i10) {
        return ((J) this.supportedPlaybackQueueTypes_).g(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackQueueTypesCount() {
        return this.supportedPlaybackQueueTypes_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<Integer> getSupportedPlaybackQueueTypesList() {
        return this.supportedPlaybackQueueTypes_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int i10) {
        return this.supportedPlaybackSessionIdentifiers_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackSessionIdentifiersCount() {
        return this.supportedPlaybackSessionIdentifiers_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList() {
        return this.supportedPlaybackSessionIdentifiers_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int i10) {
        return this.supportedPlaybackSessionIdentifiers_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<? extends PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList() {
        return this.supportedPlaybackSessionIdentifiers_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getSupportedPlaybackSessionTypes(int i10) {
        return this.supportedPlaybackSessionTypes_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getSupportedPlaybackSessionTypesBytes(int i10) {
        return this.supportedPlaybackSessionTypes_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackSessionTypesCount() {
        return this.supportedPlaybackSessionTypes_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public QueueEndActionProtobuf getSupportedQueueEndActions(int i10) {
        return supportedQueueEndActions_converter_.convert(this.supportedQueueEndActions_.get(i10));
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedQueueEndActionsCount() {
        return this.supportedQueueEndActions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<QueueEndActionProtobuf> getSupportedQueueEndActionsList() {
        return new K.h(this.supportedQueueEndActions_, supportedQueueEndActions_converter_);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getSupportedRate(int i10) {
        F f10 = (F) this.supportedRate_;
        f10.f(i10);
        return f10.f55672b[i10];
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedRateCount() {
        return this.supportedRate_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public List<Float> getSupportedRateList() {
        return this.supportedRate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getTailInsertionContentItemID() {
        Object obj = this.tailInsertionContentItemID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.tailInsertionContentItemID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC4890h getTailInsertionContentItemIDBytes() {
        Object obj = this.tailInsertionContentItemID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.tailInsertionContentItemID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getUpNextItemCount() {
        return this.upNextItemCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getVocalsControlActive() {
        return this.vocalsControlActive_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getVocalsControlContinuous() {
        return this.vocalsControlContinuous_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlLevel() {
        return this.vocalsControlLevel_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlMaxLevel() {
        return this.vocalsControlMaxLevel_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlMinLevel() {
        return this.vocalsControlMinLevel_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasActive() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCanScrub() {
        return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCommand() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCurrentQueueEndAction() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasDisabledReason() {
        return (this.bitField0_ & 262144) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasEnabled() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasLocalizedShortTitle() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasLocalizedTitle() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasMaximumRating() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasMinimumRating() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasNumAvailableSkips() {
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
        return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPreferredPlaybackRate() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPresentationStyle() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasProactiveCommandOptions() {
        return (this.bitField0_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasRepeatMode() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasShuffleMode() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSkipFrequency() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSkipInterval() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerFireDate() {
        return (this.bitField0_ & 134217728) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerStopMode() {
        return (this.bitField0_ & 67108864) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerTime() {
        return (this.bitField0_ & 33554432) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasTailInsertionContentItemID() {
        return (this.bitField0_ & 268435456) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasUpNextItemCount() {
        return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlActive() {
        return (this.bitField0_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlContinuous() {
        return (this.bitField0_ & 16777216) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlLevel() {
        return (this.bitField0_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlMaxLevel() {
        return (this.bitField0_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlMinLevel() {
        return (this.bitField0_ & 8388608) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCommand()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.command_;
        }
        if (hasEnabled()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.b(getEnabled());
        }
        if (hasActive()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getActive());
        }
        if (getPreferredIntervalCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getPreferredIntervalList().hashCode();
        }
        if (hasLocalizedTitle()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getLocalizedTitle().hashCode();
        }
        if (hasLocalizedShortTitle()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getLocalizedShortTitle().hashCode();
        }
        if (hasMinimumRating()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + Float.floatToIntBits(getMinimumRating());
        }
        if (hasMaximumRating()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + Float.floatToIntBits(getMaximumRating());
        }
        if (getSupportedRateCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getSupportedRateList().hashCode();
        }
        if (hasRepeatMode()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + this.repeatMode_;
        }
        if (hasShuffleMode()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + this.shuffleMode_;
        }
        if (hasPresentationStyle()) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + getPresentationStyle();
        }
        if (hasSkipInterval()) {
            iHashCode = b.a(iHashCode, 37, 13, 53) + getSkipInterval();
        }
        if (hasNumAvailableSkips()) {
            iHashCode = b.a(iHashCode, 37, 14, 53) + getNumAvailableSkips();
        }
        if (hasSkipFrequency()) {
            iHashCode = b.a(iHashCode, 37, 15, 53) + getSkipFrequency();
        }
        if (hasCanScrub()) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getCanScrub();
        }
        if (getSupportedPlaybackQueueTypesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + getSupportedPlaybackQueueTypesList().hashCode();
        }
        if (getSupportedCustomQueueIdentifierCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 18, 53) + getSupportedCustomQueueIdentifierList().hashCode();
        }
        if (getSupportedInsertionPositionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 19, 53) + getSupportedInsertionPositionsList().hashCode();
        }
        if (hasUpNextItemCount()) {
            iHashCode = b.a(iHashCode, 37, 21, 53) + getUpNextItemCount();
        }
        if (hasPreferredPlaybackRate()) {
            iHashCode = b.a(iHashCode, 37, 22, 53) + Float.floatToIntBits(getPreferredPlaybackRate());
        }
        if (getSupportedPlaybackSessionTypesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 23, 53) + getSupportedPlaybackSessionTypesList().hashCode();
        }
        if (getCurrentPlaybackSessionTypesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 24, 53) + getCurrentPlaybackSessionTypesList().hashCode();
        }
        if (hasPlaybackSessionIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 25, 53) + getPlaybackSessionIdentifier().hashCode();
        }
        if (hasCurrentQueueEndAction()) {
            iHashCode = b.a(iHashCode, 37, 26, 53) + this.currentQueueEndAction_;
        }
        if (getSupportedQueueEndActionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 27, 53) + this.supportedQueueEndActions_.hashCode();
        }
        if (hasDisabledReason()) {
            iHashCode = b.a(iHashCode, 37, 28, 53) + this.disabledReason_;
        }
        if (getSupportedPlaybackSessionIdentifiersCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 29, 53) + getSupportedPlaybackSessionIdentifiersList().hashCode();
        }
        if (hasProactiveCommandOptions()) {
            iHashCode = b.a(iHashCode, 37, 30, 53) + getProactiveCommandOptions().hashCode();
        }
        if (hasVocalsControlActive()) {
            iHashCode = b.a(iHashCode, 37, 31, 53) + K.b(getVocalsControlActive());
        }
        if (hasVocalsControlLevel()) {
            iHashCode = b.a(iHashCode, 37, 32, 53) + Float.floatToIntBits(getVocalsControlLevel());
        }
        if (hasVocalsControlMaxLevel()) {
            iHashCode = b.a(iHashCode, 37, 33, 53) + Float.floatToIntBits(getVocalsControlMaxLevel());
        }
        if (hasVocalsControlMinLevel()) {
            iHashCode = b.a(iHashCode, 37, 34, 53) + Float.floatToIntBits(getVocalsControlMinLevel());
        }
        if (hasVocalsControlContinuous()) {
            iHashCode = b.a(iHashCode, 37, 35, 53) + K.b(getVocalsControlContinuous());
        }
        if (hasSleepTimerTime()) {
            iHashCode = b.a(iHashCode, 37, 36, 53) + K.c(Double.doubleToLongBits(getSleepTimerTime()));
        }
        if (hasSleepTimerStopMode()) {
            iHashCode = b.a(iHashCode, 37, 38, 53) + this.sleepTimerStopMode_;
        }
        if (hasSleepTimerFireDate()) {
            iHashCode = b.a(iHashCode, 37, 39, 53) + K.c(Double.doubleToLongBits(getSleepTimerFireDate()));
        }
        if (hasTailInsertionContentItemID()) {
            iHashCode = b.a(iHashCode, 37, 40, 53) + getTailInsertionContentItemID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable;
        fVar.c(CommandInfoProtobuf.class, Builder.class);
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
        if (!hasProactiveCommandOptions() || getProactiveCommandOptions().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new CommandInfoProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.command_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.x(2, this.enabled_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.active_);
        }
        for (int i10 = 0; i10 < this.preferredInterval_.size(); i10++) {
            r rVar = (r) this.preferredInterval_;
            rVar.f(i10);
            abstractC4896k.B(4, rVar.f56453b[i10]);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 5, this.localizedTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.G(this.minimumRating_, 6);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.G(this.maximumRating_, 7);
        }
        for (int i11 = 0; i11 < this.supportedRate_.size(); i11++) {
            F f10 = (F) this.supportedRate_;
            f10.f(i11);
            abstractC4896k.G(f10.f55672b[i11], 8);
        }
        if ((this.bitField0_ & 16) != 0) {
            I.writeString(abstractC4896k, 9, this.localizedShortTitle_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.H(10, this.repeatMode_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.H(11, this.shuffleMode_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.H(12, this.presentationStyle_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC4896k.H(13, this.skipInterval_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.H(14, this.numAvailableSkips_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC4896k.H(15, this.skipFrequency_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC4896k.H(16, this.canScrub_);
        }
        for (int i12 = 0; i12 < this.supportedPlaybackQueueTypes_.size(); i12++) {
            abstractC4896k.H(17, ((J) this.supportedPlaybackQueueTypes_).g(i12));
        }
        for (int i13 = 0; i13 < this.supportedCustomQueueIdentifier_.size(); i13++) {
            I.writeString(abstractC4896k, 18, this.supportedCustomQueueIdentifier_.C(i13));
        }
        for (int i14 = 0; i14 < this.supportedInsertionPositions_.size(); i14++) {
            abstractC4896k.H(19, ((J) this.supportedInsertionPositions_).g(i14));
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC4896k.H(21, this.upNextItemCount_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC4896k.G(this.preferredPlaybackRate_, 22);
        }
        for (int i15 = 0; i15 < this.supportedPlaybackSessionTypes_.size(); i15++) {
            I.writeString(abstractC4896k, 23, this.supportedPlaybackSessionTypes_.C(i15));
        }
        for (int i16 = 0; i16 < this.currentPlaybackSessionTypes_.size(); i16++) {
            I.writeString(abstractC4896k, 24, this.currentPlaybackSessionTypes_.C(i16));
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            I.writeString(abstractC4896k, 25, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC4896k.H(26, this.currentQueueEndAction_);
        }
        for (int i17 = 0; i17 < this.supportedQueueEndActions_.size(); i17++) {
            abstractC4896k.H(27, this.supportedQueueEndActions_.get(i17).intValue());
        }
        if ((this.bitField0_ & 262144) != 0) {
            abstractC4896k.H(28, this.disabledReason_);
        }
        for (int i18 = 0; i18 < this.supportedPlaybackSessionIdentifiers_.size(); i18++) {
            abstractC4896k.J(29, this.supportedPlaybackSessionIdentifiers_.get(i18));
        }
        if ((this.bitField0_ & 524288) != 0) {
            abstractC4896k.J(30, getProactiveCommandOptions());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            abstractC4896k.x(31, this.vocalsControlActive_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            abstractC4896k.G(this.vocalsControlLevel_, 32);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            abstractC4896k.G(this.vocalsControlMaxLevel_, 33);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            abstractC4896k.G(this.vocalsControlMinLevel_, 34);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            abstractC4896k.x(35, this.vocalsControlContinuous_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            abstractC4896k.B(36, this.sleepTimerTime_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            abstractC4896k.H(38, this.sleepTimerStopMode_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            abstractC4896k.B(39, this.sleepTimerFireDate_);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            I.writeString(abstractC4896k, 40, this.tailInsertionContentItemID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private CommandInfoProtobuf(I.b<?> bVar) {
        super(bVar);
        this.command_ = 0;
        this.enabled_ = false;
        this.active_ = false;
        this.localizedTitle_ = "";
        this.localizedShortTitle_ = "";
        this.minimumRating_ = 0.0f;
        this.maximumRating_ = 0.0f;
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.presentationStyle_ = 0;
        this.skipInterval_ = 0;
        this.numAvailableSkips_ = 0;
        this.skipFrequency_ = 0;
        this.canScrub_ = 0;
        this.upNextItemCount_ = 0;
        this.preferredPlaybackRate_ = 0.0f;
        this.playbackSessionIdentifier_ = "";
        this.currentQueueEndAction_ = 0;
        this.disabledReason_ = 0;
        this.vocalsControlActive_ = false;
        this.vocalsControlLevel_ = 0.0f;
        this.vocalsControlMaxLevel_ = 0.0f;
        this.vocalsControlMinLevel_ = 0.0f;
        this.vocalsControlContinuous_ = false;
        this.sleepTimerTime_ = 0.0d;
        this.sleepTimerStopMode_ = 0;
        this.sleepTimerFireDate_ = 0.0d;
        this.tailInsertionContentItemID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CommandInfoProtobuf commandInfoProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(commandInfoProtobuf);
    }

    public static CommandInfoProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public w0 getCurrentPlaybackSessionTypesList() {
        return this.currentPlaybackSessionTypes_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public w0 getSupportedCustomQueueIdentifierList() {
        return this.supportedCustomQueueIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public w0 getSupportedPlaybackSessionTypesList() {
        return this.supportedPlaybackSessionTypes_;
    }

    public static CommandInfoProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (CommandInfoProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public CommandInfoProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CommandInfoProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static CommandInfoProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static CommandInfoProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (CommandInfoProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static CommandInfoProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (CommandInfoProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (CommandInfoProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (CommandInfoProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }

    private CommandInfoProtobuf() {
        this.command_ = 0;
        this.enabled_ = false;
        this.active_ = false;
        this.localizedTitle_ = "";
        this.localizedShortTitle_ = "";
        this.minimumRating_ = 0.0f;
        this.maximumRating_ = 0.0f;
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.presentationStyle_ = 0;
        this.skipInterval_ = 0;
        this.numAvailableSkips_ = 0;
        this.skipFrequency_ = 0;
        this.canScrub_ = 0;
        this.upNextItemCount_ = 0;
        this.preferredPlaybackRate_ = 0.0f;
        this.playbackSessionIdentifier_ = "";
        this.currentQueueEndAction_ = 0;
        this.disabledReason_ = 0;
        this.vocalsControlActive_ = false;
        this.vocalsControlLevel_ = 0.0f;
        this.vocalsControlMaxLevel_ = 0.0f;
        this.vocalsControlMinLevel_ = 0.0f;
        this.vocalsControlContinuous_ = false;
        this.sleepTimerTime_ = 0.0d;
        this.sleepTimerStopMode_ = 0;
        this.sleepTimerFireDate_ = 0.0d;
        this.tailInsertionContentItemID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.command_ = 0;
        this.preferredInterval_ = I.emptyDoubleList();
        this.localizedTitle_ = "";
        this.localizedShortTitle_ = "";
        this.supportedRate_ = I.emptyFloatList();
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.supportedPlaybackQueueTypes_ = I.emptyIntList();
        P p8 = P.f55801c;
        this.supportedCustomQueueIdentifier_ = p8;
        this.supportedInsertionPositions_ = I.emptyIntList();
        this.supportedPlaybackSessionTypes_ = p8;
        this.currentPlaybackSessionTypes_ = p8;
        this.playbackSessionIdentifier_ = "";
        this.currentQueueEndAction_ = 0;
        List list = Collections.EMPTY_LIST;
        this.supportedQueueEndActions_ = list;
        this.disabledReason_ = 0;
        this.supportedPlaybackSessionIdentifiers_ = list;
        this.sleepTimerStopMode_ = 0;
        this.tailInsertionContentItemID_ = "";
    }
}
