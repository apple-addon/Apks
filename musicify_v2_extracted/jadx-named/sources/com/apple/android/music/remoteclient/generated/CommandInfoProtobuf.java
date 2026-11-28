package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17981d;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17939F;
import com.google.protobuf.C17947J;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18009r;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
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
public final class CommandInfoProtobuf extends AbstractC17945I implements CommandInfoProtobufOrBuilder {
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
    private InterfaceC17961Q currentPlaybackSessionTypes_;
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
    private C17949K.b preferredInterval_;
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
    private InterfaceC17961Q supportedCustomQueueIdentifier_;
    private C17949K.g supportedInsertionPositions_;
    private C17949K.g supportedPlaybackQueueTypes_;
    private List<PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
    private InterfaceC17961Q supportedPlaybackSessionTypes_;
    private List<Integer> supportedQueueEndActions_;
    private C17949K.f supportedRate_;
    private volatile Object tailInsertionContentItemID_;
    private int upNextItemCount_;
    private boolean vocalsControlActive_;
    private boolean vocalsControlContinuous_;
    private float vocalsControlLevel_;
    private float vocalsControlMaxLevel_;
    private float vocalsControlMinLevel_;
    private static final C17949K.h.a<Integer, QueueEndActionProtobuf> supportedQueueEndActions_converter_ = new C17949K.h.a<Integer, QueueEndActionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.1
        @Override // com.google.protobuf.C17949K.h.a
        public QueueEndActionProtobuf convert(Integer num) {
            QueueEndActionProtobuf queueEndActionProtobufForNumber = QueueEndActionProtobuf.forNumber(num.intValue());
            return queueEndActionProtobufForNumber == null ? QueueEndActionProtobuf.Clear : queueEndActionProtobufForNumber;
        }
    };
    private static final CommandInfoProtobuf DEFAULT_INSTANCE = new CommandInfoProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<CommandInfoProtobuf> PARSER = new AbstractC17979c<CommandInfoProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.2
        @Override // com.google.protobuf.InterfaceC18012s0
        public CommandInfoProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = CommandInfoProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements CommandInfoProtobufOrBuilder {
        private boolean active_;
        private int bitField0_;
        private int bitField1_;
        private int canScrub_;
        private int command_;
        private InterfaceC17961Q currentPlaybackSessionTypes_;
        private int currentQueueEndAction_;
        private int disabledReason_;
        private boolean enabled_;
        private Object localizedShortTitle_;
        private Object localizedTitle_;
        private float maximumRating_;
        private float minimumRating_;
        private int numAvailableSkips_;
        private Object playbackSessionIdentifier_;
        private C17949K.b preferredInterval_;
        private float preferredPlaybackRate_;
        private int presentationStyle_;
        private C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> proactiveCommandOptionsBuilder_;
        private CommandOptionsProtobuf proactiveCommandOptions_;
        private int repeatMode_;
        private int shuffleMode_;
        private int skipFrequency_;
        private int skipInterval_;
        private double sleepTimerFireDate_;
        private int sleepTimerStopMode_;
        private double sleepTimerTime_;
        private InterfaceC17961Q supportedCustomQueueIdentifier_;
        private C17949K.g supportedInsertionPositions_;
        private C17949K.g supportedPlaybackQueueTypes_;
        private C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> supportedPlaybackSessionIdentifiersBuilder_;
        private List<PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
        private InterfaceC17961Q supportedPlaybackSessionTypes_;
        private List<Integer> supportedQueueEndActions_;
        private C17949K.f supportedRate_;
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
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                commandInfoProtobuf.presentationStyle_ = this.presentationStyle_;
                i10 |= 512;
            }
            if ((i11 & 4096) != 0) {
                commandInfoProtobuf.skipInterval_ = this.skipInterval_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                commandInfoProtobuf.numAvailableSkips_ = this.numAvailableSkips_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                commandInfoProtobuf.skipFrequency_ = this.skipFrequency_;
                i10 |= 4096;
            }
            if ((i11 & 32768) != 0) {
                commandInfoProtobuf.canScrub_ = this.canScrub_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & 524288) != 0) {
                commandInfoProtobuf.upNextItemCount_ = this.upNextItemCount_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 1048576) != 0) {
                commandInfoProtobuf.preferredPlaybackRate_ = this.preferredPlaybackRate_;
                i10 |= 32768;
            }
            if ((8388608 & i11) != 0) {
                commandInfoProtobuf.playbackSessionIdentifier_ = this.playbackSessionIdentifier_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
                C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
                commandInfoProtobuf.proactiveCommandOptions_ = c17934c0 == null ? this.proactiveCommandOptions_ : (CommandOptionsProtobuf) c17934c0.m23146b();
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
                ((AbstractC17981d) this.preferredInterval_).f57326a = false;
                this.bitField0_ = i10 & (-9);
            }
            commandInfoProtobuf.preferredInterval_ = this.preferredInterval_;
            int i11 = this.bitField0_;
            if ((i11 & 256) != 0) {
                ((AbstractC17981d) this.supportedRate_).f57326a = false;
                this.bitField0_ = i11 & (-257);
            }
            commandInfoProtobuf.supportedRate_ = this.supportedRate_;
            int i12 = this.bitField0_;
            if ((65536 & i12) != 0) {
                ((AbstractC17981d) this.supportedPlaybackQueueTypes_).f57326a = false;
                this.bitField0_ = i12 & (-65537);
            }
            commandInfoProtobuf.supportedPlaybackQueueTypes_ = this.supportedPlaybackQueueTypes_;
            if ((this.bitField0_ & 131072) != 0) {
                this.supportedCustomQueueIdentifier_ = this.supportedCustomQueueIdentifier_.mo23338o();
                this.bitField0_ &= -131073;
            }
            commandInfoProtobuf.supportedCustomQueueIdentifier_ = this.supportedCustomQueueIdentifier_;
            int i13 = this.bitField0_;
            if ((262144 & i13) != 0) {
                ((AbstractC17981d) this.supportedInsertionPositions_).f57326a = false;
                this.bitField0_ = i13 & (-262145);
            }
            commandInfoProtobuf.supportedInsertionPositions_ = this.supportedInsertionPositions_;
            if ((this.bitField0_ & 2097152) != 0) {
                this.supportedPlaybackSessionTypes_ = this.supportedPlaybackSessionTypes_.mo23338o();
                this.bitField0_ &= -2097153;
            }
            commandInfoProtobuf.supportedPlaybackSessionTypes_ = this.supportedPlaybackSessionTypes_;
            if ((this.bitField0_ & 4194304) != 0) {
                this.currentPlaybackSessionTypes_ = this.currentPlaybackSessionTypes_.mo23338o();
                this.bitField0_ &= -4194305;
            }
            commandInfoProtobuf.currentPlaybackSessionTypes_ = this.currentPlaybackSessionTypes_;
            if ((this.bitField0_ & 33554432) != 0) {
                this.supportedQueueEndActions_ = Collections.unmodifiableList(this.supportedQueueEndActions_);
                this.bitField0_ &= -33554433;
            }
            commandInfoProtobuf.supportedQueueEndActions_ = this.supportedQueueEndActions_;
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                commandInfoProtobuf.supportedPlaybackSessionIdentifiers_ = c18026z0.m23998g();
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
                this.currentPlaybackSessionTypes_ = new C17959P(this.currentPlaybackSessionTypes_);
                this.bitField0_ |= 4194304;
            }
        }

        private void ensurePreferredIntervalIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.preferredInterval_ = AbstractC17945I.mutableCopy(this.preferredInterval_);
                this.bitField0_ |= 8;
            }
        }

        private void ensureSupportedCustomQueueIdentifierIsMutable() {
            if ((this.bitField0_ & 131072) == 0) {
                this.supportedCustomQueueIdentifier_ = new C17959P(this.supportedCustomQueueIdentifier_);
                this.bitField0_ |= 131072;
            }
        }

        private void ensureSupportedInsertionPositionsIsMutable() {
            if ((this.bitField0_ & 262144) == 0) {
                this.supportedInsertionPositions_ = AbstractC17945I.mutableCopy(this.supportedInsertionPositions_);
                this.bitField0_ |= 262144;
            }
        }

        private void ensureSupportedPlaybackQueueTypesIsMutable() {
            if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                this.supportedPlaybackQueueTypes_ = AbstractC17945I.mutableCopy(this.supportedPlaybackQueueTypes_);
                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
                this.supportedPlaybackSessionTypes_ = new C17959P(this.supportedPlaybackSessionTypes_);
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
                this.supportedRate_ = AbstractC17945I.mutableCopy(this.supportedRate_);
                this.bitField0_ |= 256;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor;
        }

        private C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> getProactiveCommandOptionsFieldBuilder() {
            if (this.proactiveCommandOptionsBuilder_ == null) {
                this.proactiveCommandOptionsBuilder_ = new C17934C0<>(getProactiveCommandOptions(), getParentForChildren(), isClean());
                this.proactiveCommandOptions_ = null;
            }
            return this.proactiveCommandOptionsBuilder_;
        }

        private C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersFieldBuilder() {
            if (this.supportedPlaybackSessionIdentifiersBuilder_ == null) {
                this.supportedPlaybackSessionIdentifiersBuilder_ = new C18026z0<>(this.supportedPlaybackSessionIdentifiers_, (this.bitField0_ & 134217728) != 0, getParentForChildren(), isClean());
                this.supportedPlaybackSessionIdentifiers_ = null;
            }
            return this.supportedPlaybackSessionIdentifiersBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getSupportedPlaybackSessionIdentifiersFieldBuilder();
                getProactiveCommandOptionsFieldBuilder();
            }
        }

        public Builder addAllCurrentPlaybackSessionTypes(Iterable<String> iterable) {
            ensureCurrentPlaybackSessionTypesIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.currentPlaybackSessionTypes_);
            onChanged();
            return this;
        }

        public Builder addAllPreferredInterval(Iterable<? extends Double> iterable) {
            ensurePreferredIntervalIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.preferredInterval_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedCustomQueueIdentifier(Iterable<String> iterable) {
            ensureSupportedCustomQueueIdentifierIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedCustomQueueIdentifier_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedInsertionPositions(Iterable<? extends Integer> iterable) {
            ensureSupportedInsertionPositionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedInsertionPositions_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackQueueTypes(Iterable<? extends Integer> iterable) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackQueueTypes_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackSessionIdentifiers(Iterable<? extends PreloadedPlaybackSessionInfo> iterable) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackSessionIdentifiers_);
            onChanged();
            return this;
        }

        public Builder addAllSupportedPlaybackSessionTypes(Iterable<String> iterable) {
            ensureSupportedPlaybackSessionTypesIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedPlaybackSessionTypes_);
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
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedRate_);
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

        public Builder addCurrentPlaybackSessionTypesBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureCurrentPlaybackSessionTypesIsMutable();
            this.currentPlaybackSessionTypes_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addPreferredInterval(double d10) {
            ensurePreferredIntervalIsMutable();
            ((C18009r) this.preferredInterval_).m23979e(d10);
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

        public Builder addSupportedCustomQueueIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureSupportedCustomQueueIdentifierIsMutable();
            this.supportedCustomQueueIdentifier_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addSupportedInsertionPositions(int i10) {
            ensureSupportedInsertionPositionsIsMutable();
            ((C17947J) this.supportedInsertionPositions_).m23273e(i10);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackQueueTypes(int i10) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            ((C17947J) this.supportedPlaybackQueueTypes_).m23273e(i10);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(preloadedPlaybackSessionInfo);
                return this;
            }
            preloadedPlaybackSessionInfo.getClass();
            ensureSupportedPlaybackSessionIdentifiersIsMutable();
            this.supportedPlaybackSessionIdentifiers_.add(preloadedPlaybackSessionInfo);
            onChanged();
            return this;
        }

        public PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder() {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().m23995d(PreloadedPlaybackSessionInfo.getDefaultInstance());
        }

        public Builder addSupportedPlaybackSessionTypes(String str) {
            str.getClass();
            ensureSupportedPlaybackSessionTypesIsMutable();
            this.supportedPlaybackSessionTypes_.add(str);
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionTypesBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureSupportedPlaybackSessionTypesIsMutable();
            this.supportedPlaybackSessionTypes_.mo23336G(abstractC17989h);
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
            ((C17939F) this.supportedRate_).m23216e(f10);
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
            this.currentPlaybackSessionTypes_ = C17959P.f57279c;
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
            this.preferredInterval_ = AbstractC17945I.emptyDoubleList();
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
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            this.supportedCustomQueueIdentifier_ = C17959P.f57279c;
            this.bitField0_ &= -131073;
            onChanged();
            return this;
        }

        public Builder clearSupportedInsertionPositions() {
            this.supportedInsertionPositions_ = AbstractC17945I.emptyIntList();
            this.bitField0_ &= -262145;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackQueueTypes() {
            this.supportedPlaybackQueueTypes_ = AbstractC17945I.emptyIntList();
            this.bitField0_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackSessionIdentifiers() {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.supportedPlaybackSessionIdentifiers_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -134217729;
            onChanged();
            return this;
        }

        public Builder clearSupportedPlaybackSessionTypes() {
            this.supportedPlaybackSessionTypes_ = C17959P.f57279c;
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
            this.supportedRate_ = AbstractC17945I.emptyFloatList();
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
        public AbstractC17989h getCurrentPlaybackSessionTypesBytes(int i10) {
            return this.currentPlaybackSessionTypes_.mo23339t(i10);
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedShortTitle_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC17989h getLocalizedShortTitleBytes() {
            Object obj = this.localizedShortTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedShortTitle_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getLocalizedTitle() {
            Object obj = this.localizedTitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedTitle_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC17989h getLocalizedTitleBytes() {
            Object obj = this.localizedTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedTitle_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playbackSessionIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC17989h getPlaybackSessionIdentifierBytes() {
            Object obj = this.playbackSessionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackSessionIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getPreferredInterval(int i10) {
            C18009r c18009r = (C18009r) this.preferredInterval_;
            c18009r.m23980f(i10);
            return c18009r.f57950b[i10];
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
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 != null) {
                return (CommandOptionsProtobuf) c17934c0.m23149e();
            }
            CommandOptionsProtobuf commandOptionsProtobuf = this.proactiveCommandOptions_;
            return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
        }

        public CommandOptionsProtobuf.Builder getProactiveCommandOptionsBuilder() {
            this.bitField0_ |= 268435456;
            onChanged();
            return (CommandOptionsProtobuf.Builder) getProactiveCommandOptionsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder() {
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 != null) {
                return (CommandOptionsProtobufOrBuilder) c17934c0.m23150f();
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
        public AbstractC17989h getSupportedCustomQueueIdentifierBytes(int i10) {
            return this.supportedCustomQueueIdentifier_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedCustomQueueIdentifierCount() {
            return this.supportedCustomQueueIdentifier_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedInsertionPositions(int i10) {
            return ((C17947J) this.supportedInsertionPositions_).m23275g(i10);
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
            return ((C17947J) this.supportedPlaybackQueueTypes_).m23275g(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackQueueTypesCount() {
            return this.supportedPlaybackQueueTypes_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<Integer> getSupportedPlaybackQueueTypesList() {
            return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? Collections.unmodifiableList(this.supportedPlaybackQueueTypes_) : this.supportedPlaybackQueueTypes_;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int i10) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            return c18026z0 == null ? this.supportedPlaybackSessionIdentifiers_.get(i10) : (PreloadedPlaybackSessionInfo) c18026z0.m24004m(i10, false);
        }

        public PreloadedPlaybackSessionInfo.Builder getSupportedPlaybackSessionIdentifiersBuilder(int i10) {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().m24002k(i10);
        }

        public List<PreloadedPlaybackSessionInfo.Builder> getSupportedPlaybackSessionIdentifiersBuilderList() {
            return getSupportedPlaybackSessionIdentifiersFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackSessionIdentifiersCount() {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            return c18026z0 == null ? this.supportedPlaybackSessionIdentifiers_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList() {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.supportedPlaybackSessionIdentifiers_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int i10) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            return c18026z0 == null ? this.supportedPlaybackSessionIdentifiers_.get(i10) : (PreloadedPlaybackSessionInfoOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public List<? extends PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList() {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.supportedPlaybackSessionIdentifiers_);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public String getSupportedPlaybackSessionTypes(int i10) {
            return this.supportedPlaybackSessionTypes_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC17989h getSupportedPlaybackSessionTypesBytes(int i10) {
            return this.supportedPlaybackSessionTypes_.mo23339t(i10);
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
            return new C17949K.h(this.supportedQueueEndActions_, CommandInfoProtobuf.supportedQueueEndActions_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getSupportedRate(int i10) {
            C17939F c17939f = (C17939F) this.supportedRate_;
            c17939f.m23217f(i10);
            return c17939f.f57149b[i10];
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.tailInsertionContentItemID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public AbstractC17989h getTailInsertionContentItemIDBytes() {
            Object obj = this.tailInsertionContentItemID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.tailInsertionContentItemID_ = hVarM23436g;
            return hVarM23436g;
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
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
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
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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
            return (this.bitField0_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMaxLevel() {
            return (this.bitField0_ & Integer.MIN_VALUE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMinLevel() {
            return (this.bitField1_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable;
            fVar.m23256c(CommandInfoProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasProactiveCommandOptions() || getProactiveCommandOptions().isInitialized();
        }

        public Builder mergeProactiveCommandOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            CommandOptionsProtobuf commandOptionsProtobuf2;
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(commandOptionsProtobuf);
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
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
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

        public Builder setLocalizedShortTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedShortTitle_ = abstractC17989h;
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

        public Builder setLocalizedTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedTitle_ = abstractC17989h;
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
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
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

        public Builder setPlaybackSessionIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackSessionIdentifier_ = abstractC17989h;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setPreferredInterval(int i10, double d10) {
            ensurePreferredIntervalIsMutable();
            C18009r c18009r = (C18009r) this.preferredInterval_;
            c18009r.m23429d();
            c18009r.m23980f(i10);
            double[] dArr = c18009r.f57950b;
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
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setProactiveCommandOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 == null) {
                commandOptionsProtobuf.getClass();
                this.proactiveCommandOptions_ = commandOptionsProtobuf;
            } else {
                c17934c0.m23153i(commandOptionsProtobuf);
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
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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
            C17947J c17947j = (C17947J) this.supportedInsertionPositions_;
            c17947j.m23429d();
            c17947j.m23274f(i10);
            int[] iArr = c17947j.f57245b;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackQueueTypes(int i10, int i11) {
            ensureSupportedPlaybackQueueTypesIsMutable();
            C17947J c17947j = (C17947J) this.supportedPlaybackQueueTypes_;
            c17947j.m23429d();
            c17947j.m23274f(i10);
            int[] iArr = c17947j.f57245b;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, preloadedPlaybackSessionInfo);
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
            C17939F c17939f = (C17939F) this.supportedRate_;
            c17939f.m23429d();
            c17939f.m23217f(i10);
            float[] fArr = c17939f.f57149b;
            float f11 = fArr[i10];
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

        public Builder setTailInsertionContentItemIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.tailInsertionContentItemID_ = abstractC17989h;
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
            this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public InterfaceC18020w0 getCurrentPlaybackSessionTypesList() {
            return this.currentPlaybackSessionTypes_.mo23338o();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public InterfaceC18020w0 getSupportedCustomQueueIdentifierList() {
            return this.supportedCustomQueueIdentifier_.mo23338o();
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public InterfaceC18020w0 getSupportedPlaybackSessionTypesList() {
            return this.supportedPlaybackSessionTypes_.mo23338o();
        }

        private Builder() {
            this.command_ = 0;
            this.preferredInterval_ = AbstractC17945I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.supportedRate_ = AbstractC17945I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.supportedPlaybackQueueTypes_ = AbstractC17945I.emptyIntList();
            C17959P c17959p = C17959P.f57279c;
            this.supportedCustomQueueIdentifier_ = c17959p;
            this.supportedInsertionPositions_ = AbstractC17945I.emptyIntList();
            this.supportedPlaybackSessionTypes_ = c17959p;
            this.currentPlaybackSessionTypes_ = c17959p;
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public CommandInfoProtobuf build() {
            CommandInfoProtobuf commandInfoProtobufBuildPartial = buildPartial();
            if (commandInfoProtobufBuildPartial.isInitialized()) {
                return commandInfoProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) commandInfoProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public CommandInfoProtobuf getDefaultInstanceForType() {
            return CommandInfoProtobuf.getDefaultInstance();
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

        public PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder(int i10) {
            return (PreloadedPlaybackSessionInfo.Builder) getSupportedPlaybackSessionIdentifiersFieldBuilder().m23994c(i10, PreloadedPlaybackSessionInfo.getDefaultInstance());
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
            this.bitField1_ = 0;
            this.command_ = 0;
            this.enabled_ = false;
            this.active_ = false;
            this.preferredInterval_ = AbstractC17945I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.minimumRating_ = 0.0f;
            this.maximumRating_ = 0.0f;
            this.supportedRate_ = AbstractC17945I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.presentationStyle_ = 0;
            this.skipInterval_ = 0;
            this.numAvailableSkips_ = 0;
            this.skipFrequency_ = 0;
            this.canScrub_ = 0;
            this.supportedPlaybackQueueTypes_ = AbstractC17945I.emptyIntList();
            C17959P c17959p = C17959P.f57279c;
            this.supportedCustomQueueIdentifier_ = c17959p;
            this.bitField0_ &= -131073;
            this.supportedInsertionPositions_ = AbstractC17945I.emptyIntList();
            this.upNextItemCount_ = 0;
            this.preferredPlaybackRate_ = 0.0f;
            this.supportedPlaybackSessionTypes_ = c17959p;
            int i10 = this.bitField0_;
            this.currentPlaybackSessionTypes_ = c17959p;
            this.bitField0_ = (-6291457) & i10;
            this.playbackSessionIdentifier_ = "";
            this.currentQueueEndAction_ = 0;
            List list = Collections.EMPTY_LIST;
            this.supportedQueueEndActions_ = list;
            this.bitField0_ = i10 & (-39845889);
            this.disabledReason_ = 0;
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 == null) {
                this.supportedPlaybackSessionIdentifiers_ = list;
            } else {
                this.supportedPlaybackSessionIdentifiers_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -134217729;
            this.proactiveCommandOptions_ = null;
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 == null) {
                preloadedPlaybackSessionInfo.getClass();
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(i10, preloadedPlaybackSessionInfo);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, preloadedPlaybackSessionInfo);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof CommandInfoProtobuf) {
                return mergeFrom((CommandInfoProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setProactiveCommandOptions(CommandOptionsProtobuf.Builder builder) {
            C17934C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c17934c0 = this.proactiveCommandOptionsBuilder_;
            if (c17934c0 == null) {
                this.proactiveCommandOptions_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo.Builder builder) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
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
                if (!this.supportedPlaybackSessionIdentifiersBuilder_.f57985b.isEmpty()) {
                    this.supportedPlaybackSessionIdentifiersBuilder_.m23993b(commandInfoProtobuf.supportedPlaybackSessionIdentifiers_);
                } else {
                    this.supportedPlaybackSessionIdentifiersBuilder_.f57984a = null;
                    this.supportedPlaybackSessionIdentifiersBuilder_ = null;
                    this.supportedPlaybackSessionIdentifiers_ = commandInfoProtobuf.supportedPlaybackSessionIdentifiers_;
                    this.bitField0_ &= -134217729;
                    this.supportedPlaybackSessionIdentifiersBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getSupportedPlaybackSessionIdentifiersFieldBuilder() : null;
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
            mo32335mergeUnknownFields(commandInfoProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(PreloadedPlaybackSessionInfo.Builder builder) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addSupportedPlaybackSessionIdentifiers(int i10, PreloadedPlaybackSessionInfo.Builder builder) {
            C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
            if (c18026z0 == null) {
                ensureSupportedPlaybackSessionIdentifiersIsMutable();
                this.supportedPlaybackSessionIdentifiers_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.command_ = 0;
            this.preferredInterval_ = AbstractC17945I.emptyDoubleList();
            this.localizedTitle_ = "";
            this.localizedShortTitle_ = "";
            this.supportedRate_ = AbstractC17945I.emptyFloatList();
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.supportedPlaybackQueueTypes_ = AbstractC17945I.emptyIntList();
            C17959P c17959p = C17959P.f57279c;
            this.supportedCustomQueueIdentifier_ = c17959p;
            this.supportedInsertionPositions_ = AbstractC17945I.emptyIntList();
            this.supportedPlaybackSessionTypes_ = c17959p;
            this.currentPlaybackSessionTypes_ = c17959p;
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
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (CommandProtobuf.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.command_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 16:
                                this.enabled_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.active_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                double dMo23474n = abstractC17991i.mo23474n();
                                ensurePreferredIntervalIsMutable();
                                ((C18009r) this.preferredInterval_).m23979e(dMo23474n);
                                continue;
                            case 34:
                                int iMo23471k = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                ensurePreferredIntervalIsMutable();
                                while (abstractC17991i.mo23467e() > 0) {
                                    ((C18009r) this.preferredInterval_).m23979e(abstractC17991i.mo23474n());
                                }
                                abstractC17991i.mo23470j(iMo23471k);
                                continue;
                            case 42:
                                this.localizedTitle_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                                continue;
                            case 53:
                                this.minimumRating_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 64;
                                continue;
                            case 61:
                                this.maximumRating_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 128;
                                continue;
                            case 66:
                                int iMo23471k2 = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                ensureSupportedRateIsMutable();
                                while (abstractC17991i.mo23467e() > 0) {
                                    ((C17939F) this.supportedRate_).m23216e(abstractC17991i.mo23478r());
                                }
                                abstractC17991i.mo23470j(iMo23471k2);
                                continue;
                            case 69:
                                float fMo23478r = abstractC17991i.mo23478r();
                                ensureSupportedRateIsMutable();
                                ((C17939F) this.supportedRate_).m23216e(fMo23478r);
                                continue;
                            case 74:
                                this.localizedShortTitle_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                                continue;
                            case 80:
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (RepeatModeProtobuf.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(10, iMo23475o2);
                                } else {
                                    this.repeatMode_ = iMo23475o2;
                                    this.bitField0_ |= 512;
                                    continue;
                                }
                                break;
                            case 88:
                                int iMo23475o3 = abstractC17991i.mo23475o();
                                if (ShuffleModeProtobuf.forNumber(iMo23475o3) == null) {
                                    mergeUnknownVarintField(11, iMo23475o3);
                                } else {
                                    this.shuffleMode_ = iMo23475o3;
                                    this.bitField0_ |= 1024;
                                    continue;
                                }
                                break;
                            case 96:
                                this.presentationStyle_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.skipInterval_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 4096;
                                continue;
                            case 112:
                                this.numAvailableSkips_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 120:
                                this.skipFrequency_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 128:
                                this.canScrub_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 32768;
                                continue;
                            case C13449BR.explanation /* 136 */:
                                int iMo23480t = abstractC17991i.mo23480t();
                                ensureSupportedPlaybackQueueTypesIsMutable();
                                ((C17947J) this.supportedPlaybackQueueTypes_).m23273e(iMo23480t);
                                continue;
                            case 138:
                                int iMo23471k3 = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                ensureSupportedPlaybackQueueTypesIsMutable();
                                while (abstractC17991i.mo23467e() > 0) {
                                    ((C17947J) this.supportedPlaybackQueueTypes_).m23273e(abstractC17991i.mo23480t());
                                }
                                abstractC17991i.mo23470j(iMo23471k3);
                                continue;
                            case C13449BR.footnote /* 146 */:
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureSupportedCustomQueueIdentifierIsMutable();
                                this.supportedCustomQueueIdentifier_.mo23336G(hVarMo23473m);
                                continue;
                            case C13449BR.genre /* 152 */:
                                int iMo23480t2 = abstractC17991i.mo23480t();
                                ensureSupportedInsertionPositionsIsMutable();
                                ((C17947J) this.supportedInsertionPositions_).m23273e(iMo23480t2);
                                continue;
                            case C13449BR.hasArtistLink /* 154 */:
                                int iMo23471k4 = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                ensureSupportedInsertionPositionsIsMutable();
                                while (abstractC17991i.mo23467e() > 0) {
                                    ((C17947J) this.supportedInsertionPositions_).m23273e(abstractC17991i.mo23480t());
                                }
                                abstractC17991i.mo23470j(iMo23471k4);
                                continue;
                            case C13449BR.hideDescription /* 168 */:
                                this.upNextItemCount_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 524288;
                                continue;
                            case C13449BR.horizontalMarginOverride /* 181 */:
                                this.preferredPlaybackRate_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 1048576;
                                continue;
                            case C13449BR.imageAspectRatio /* 186 */:
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                ensureSupportedPlaybackSessionTypesIsMutable();
                                this.supportedPlaybackSessionTypes_.mo23336G(hVarMo23473m2);
                                continue;
                            case C13449BR.impressionIds /* 194 */:
                                AbstractC17989h.h hVarMo23473m3 = abstractC17991i.mo23473m();
                                ensureCurrentPlaybackSessionTypesIsMutable();
                                this.currentPlaybackSessionTypes_.mo23336G(hVarMo23473m3);
                                continue;
                            case C13449BR.isActionDisabled /* 202 */:
                                this.playbackSessionIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8388608;
                                continue;
                            case C13449BR.isButtonEnabled /* 208 */:
                                int iMo23475o4 = abstractC17991i.mo23475o();
                                if (QueueEndActionProtobuf.forNumber(iMo23475o4) == null) {
                                    mergeUnknownVarintField(26, iMo23475o4);
                                } else {
                                    this.currentQueueEndAction_ = iMo23475o4;
                                    this.bitField0_ |= 16777216;
                                    continue;
                                }
                                break;
                            case C13449BR.isDigitalMaster /* 216 */:
                                int iMo23475o5 = abstractC17991i.mo23475o();
                                if (QueueEndActionProtobuf.forNumber(iMo23475o5) == null) {
                                    mergeUnknownVarintField(27, iMo23475o5);
                                } else {
                                    ensureSupportedQueueEndActionsIsMutable();
                                    this.supportedQueueEndActions_.add(Integer.valueOf(iMo23475o5));
                                    continue;
                                }
                                break;
                            case C13449BR.isDownloading /* 218 */:
                                int iMo23471k5 = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                while (abstractC17991i.mo23467e() > 0) {
                                    int iMo23475o6 = abstractC17991i.mo23475o();
                                    if (QueueEndActionProtobuf.forNumber(iMo23475o6) == null) {
                                        mergeUnknownVarintField(27, iMo23475o6);
                                    } else {
                                        ensureSupportedQueueEndActionsIsMutable();
                                        this.supportedQueueEndActions_.add(Integer.valueOf(iMo23475o6));
                                    }
                                }
                                abstractC17991i.mo23470j(iMo23471k5);
                                continue;
                            case 224:
                                int iMo23475o7 = abstractC17991i.mo23475o();
                                if (DisabledReasonProtobuf.forNumber(iMo23475o7) == null) {
                                    mergeUnknownVarintField(28, iMo23475o7);
                                } else {
                                    this.disabledReason_ = iMo23475o7;
                                    this.bitField0_ |= 67108864;
                                    continue;
                                }
                                break;
                            case C13449BR.isLast /* 234 */:
                                PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo = (PreloadedPlaybackSessionInfo) abstractC17991i.mo23482v(PreloadedPlaybackSessionInfo.PARSER, c18021x);
                                C18026z0<PreloadedPlaybackSessionInfo, PreloadedPlaybackSessionInfo.Builder, PreloadedPlaybackSessionInfoOrBuilder> c18026z0 = this.supportedPlaybackSessionIdentifiersBuilder_;
                                if (c18026z0 == null) {
                                    ensureSupportedPlaybackSessionIdentifiersIsMutable();
                                    this.supportedPlaybackSessionIdentifiers_.add(preloadedPlaybackSessionInfo);
                                } else {
                                    c18026z0.m23997f(preloadedPlaybackSessionInfo);
                                    continue;
                                }
                                break;
                            case C13449BR.isPiP /* 242 */:
                                abstractC17991i.mo23483w(getProactiveCommandOptionsFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 268435456;
                                continue;
                            case C13449BR.isProfileEditMode /* 248 */:
                                this.vocalsControlActive_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 536870912;
                                continue;
                            case C13449BR.isTitleVisible /* 261 */:
                                this.vocalsControlLevel_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case C13449BR.likeCount /* 269 */:
                                this.vocalsControlMaxLevel_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= Integer.MIN_VALUE;
                                continue;
                            case C13449BR.loading /* 277 */:
                                this.vocalsControlMinLevel_ = abstractC17991i.mo23478r();
                                this.bitField1_ |= 1;
                                continue;
                            case C13449BR.margin /* 280 */:
                                this.vocalsControlContinuous_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= 2;
                                continue;
                            case C13449BR.menuIcon /* 289 */:
                                this.sleepTimerTime_ = abstractC17991i.mo23474n();
                                this.bitField1_ |= 4;
                                continue;
                            case C13449BR.normalScale /* 304 */:
                                int iMo23475o8 = abstractC17991i.mo23475o();
                                if (SleepTimerStopModeProtobuf.forNumber(iMo23475o8) == null) {
                                    mergeUnknownVarintField(38, iMo23475o8);
                                } else {
                                    this.sleepTimerStopMode_ = iMo23475o8;
                                    this.bitField1_ |= 8;
                                    continue;
                                }
                                break;
                            case C13449BR.outOfSync /* 313 */:
                                this.sleepTimerFireDate_ = abstractC17991i.mo23474n();
                                this.bitField1_ |= 16;
                                continue;
                            case 322:
                                this.tailInsertionContentItemID_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 32;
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

    public /* synthetic */ CommandInfoProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static CommandInfoProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CommandInfoProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CommandInfoProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<CommandInfoProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
    public AbstractC17989h getCurrentPlaybackSessionTypesBytes(int i10) {
        return this.currentPlaybackSessionTypes_.mo23339t(i10);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedShortTitle_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC17989h getLocalizedShortTitleBytes() {
        Object obj = this.localizedShortTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedShortTitle_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getLocalizedTitle() {
        Object obj = this.localizedTitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedTitle_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC17989h getLocalizedTitleBytes() {
        Object obj = this.localizedTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedTitle_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<CommandInfoProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public String getPlaybackSessionIdentifier() {
        Object obj = this.playbackSessionIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playbackSessionIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC17989h getPlaybackSessionIdentifierBytes() {
        Object obj = this.playbackSessionIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackSessionIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getPreferredInterval(int i10) {
        C18009r c18009r = (C18009r) this.preferredInterval_;
        c18009r.m23980f(i10);
        return c18009r.f57950b[i10];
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.command_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23559b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23559b(3);
        }
        int size = getPreferredIntervalList().size() + (getPreferredIntervalList().size() * 8) + iM23563f;
        if ((this.bitField0_ & 8) != 0) {
            size += AbstractC17945I.computeStringSize(5, this.localizedTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            size += AbstractC17995k.m23566i(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            size += AbstractC17995k.m23566i(7);
        }
        int size2 = getSupportedRateList().size() + (getSupportedRateList().size() * 4) + size;
        if ((this.bitField0_ & 16) != 0) {
            size2 += AbstractC17945I.computeStringSize(9, this.localizedShortTitle_);
        }
        if ((this.bitField0_ & 128) != 0) {
            size2 += AbstractC17995k.m23563f(10, this.repeatMode_);
        }
        if ((this.bitField0_ & 256) != 0) {
            size2 += AbstractC17995k.m23563f(11, this.shuffleMode_);
        }
        if ((this.bitField0_ & 512) != 0) {
            size2 += AbstractC17995k.m23568k(12, this.presentationStyle_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            size2 += AbstractC17995k.m23568k(13, this.skipInterval_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            size2 += AbstractC17995k.m23568k(14, this.numAvailableSkips_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            size2 += AbstractC17995k.m23568k(15, this.skipFrequency_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            size2 += AbstractC17995k.m23568k(16, this.canScrub_);
        }
        int iM23569l = 0;
        for (int i11 = 0; i11 < this.supportedPlaybackQueueTypes_.size(); i11++) {
            iM23569l += AbstractC17995k.m23569l(((C17947J) this.supportedPlaybackQueueTypes_).m23275g(i11));
        }
        int size3 = (getSupportedPlaybackQueueTypesList().size() * 2) + size2 + iM23569l;
        int iComputeStringSizeNoTag = 0;
        for (int i12 = 0; i12 < this.supportedCustomQueueIdentifier_.size(); i12++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.supportedCustomQueueIdentifier_.mo23335C(i12));
        }
        int size4 = (getSupportedCustomQueueIdentifierList().size() * 2) + size3 + iComputeStringSizeNoTag;
        int iM23569l2 = 0;
        for (int i13 = 0; i13 < this.supportedInsertionPositions_.size(); i13++) {
            iM23569l2 += AbstractC17995k.m23569l(((C17947J) this.supportedInsertionPositions_).m23275g(i13));
        }
        int size5 = (getSupportedInsertionPositionsList().size() * 2) + size4 + iM23569l2;
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            size5 += AbstractC17995k.m23568k(21, this.upNextItemCount_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            size5 += AbstractC17995k.m23566i(22);
        }
        int iComputeStringSizeNoTag2 = 0;
        for (int i14 = 0; i14 < this.supportedPlaybackSessionTypes_.size(); i14++) {
            iComputeStringSizeNoTag2 += AbstractC17945I.computeStringSizeNoTag(this.supportedPlaybackSessionTypes_.mo23335C(i14));
        }
        int size6 = (getSupportedPlaybackSessionTypesList().size() * 2) + size5 + iComputeStringSizeNoTag2;
        int iComputeStringSizeNoTag3 = 0;
        for (int i15 = 0; i15 < this.currentPlaybackSessionTypes_.size(); i15++) {
            iComputeStringSizeNoTag3 += AbstractC17945I.computeStringSizeNoTag(this.currentPlaybackSessionTypes_.mo23335C(i15));
        }
        int size7 = (getCurrentPlaybackSessionTypesList().size() * 2) + size6 + iComputeStringSizeNoTag3;
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            size7 += AbstractC17945I.computeStringSize(25, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            size7 += AbstractC17995k.m23563f(26, this.currentQueueEndAction_);
        }
        int iM23569l3 = 0;
        for (int i16 = 0; i16 < this.supportedQueueEndActions_.size(); i16++) {
            iM23569l3 += AbstractC17995k.m23569l(this.supportedQueueEndActions_.get(i16).intValue());
        }
        int size8 = (this.supportedQueueEndActions_.size() * 2) + size7 + iM23569l3;
        if ((this.bitField0_ & 262144) != 0) {
            size8 += AbstractC17995k.m23563f(28, this.disabledReason_);
        }
        for (int i17 = 0; i17 < this.supportedPlaybackSessionIdentifiers_.size(); i17++) {
            size8 += AbstractC17995k.m23572o(29, this.supportedPlaybackSessionIdentifiers_.get(i17));
        }
        if ((this.bitField0_ & 524288) != 0) {
            size8 += AbstractC17995k.m23572o(30, getProactiveCommandOptions());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            size8 += AbstractC17995k.m23559b(31);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            size8 += AbstractC17995k.m23566i(32);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            size8 += AbstractC17995k.m23566i(33);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            size8 += AbstractC17995k.m23566i(34);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            size8 += AbstractC17995k.m23559b(35);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            size8 += AbstractC17995k.m23562e(36);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            size8 += AbstractC17995k.m23563f(38, this.sleepTimerStopMode_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            size8 += AbstractC17995k.m23562e(39);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            size8 += AbstractC17945I.computeStringSize(40, this.tailInsertionContentItemID_);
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
    public AbstractC17989h getSupportedCustomQueueIdentifierBytes(int i10) {
        return this.supportedCustomQueueIdentifier_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedCustomQueueIdentifierCount() {
        return this.supportedCustomQueueIdentifier_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedInsertionPositions(int i10) {
        return ((C17947J) this.supportedInsertionPositions_).m23275g(i10);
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
        return ((C17947J) this.supportedPlaybackQueueTypes_).m23275g(i10);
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
    public AbstractC17989h getSupportedPlaybackSessionTypesBytes(int i10) {
        return this.supportedPlaybackSessionTypes_.mo23339t(i10);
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
        return new C17949K.h(this.supportedQueueEndActions_, supportedQueueEndActions_converter_);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getSupportedRate(int i10) {
        C17939F c17939f = (C17939F) this.supportedRate_;
        c17939f.m23217f(i10);
        return c17939f.f57149b[i10];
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.tailInsertionContentItemID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public AbstractC17989h getTailInsertionContentItemIDBytes() {
        Object obj = this.tailInsertionContentItemID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.tailInsertionContentItemID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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
        return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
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
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
        return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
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
        return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCommand()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.command_;
        }
        if (hasEnabled()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23277b(getEnabled());
        }
        if (hasActive()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getActive());
        }
        if (getPreferredIntervalCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getPreferredIntervalList().hashCode();
        }
        if (hasLocalizedTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getLocalizedTitle().hashCode();
        }
        if (hasLocalizedShortTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getLocalizedShortTitle().hashCode();
        }
        if (hasMinimumRating()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + Float.floatToIntBits(getMinimumRating());
        }
        if (hasMaximumRating()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + Float.floatToIntBits(getMaximumRating());
        }
        if (getSupportedRateCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getSupportedRateList().hashCode();
        }
        if (hasRepeatMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + this.repeatMode_;
        }
        if (hasShuffleMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + this.shuffleMode_;
        }
        if (hasPresentationStyle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + getPresentationStyle();
        }
        if (hasSkipInterval()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 13, 53) + getSkipInterval();
        }
        if (hasNumAvailableSkips()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 14, 53) + getNumAvailableSkips();
        }
        if (hasSkipFrequency()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 15, 53) + getSkipFrequency();
        }
        if (hasCanScrub()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + getCanScrub();
        }
        if (getSupportedPlaybackQueueTypesCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + getSupportedPlaybackQueueTypesList().hashCode();
        }
        if (getSupportedCustomQueueIdentifierCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 18, 53) + getSupportedCustomQueueIdentifierList().hashCode();
        }
        if (getSupportedInsertionPositionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 19, 53) + getSupportedInsertionPositionsList().hashCode();
        }
        if (hasUpNextItemCount()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 21, 53) + getUpNextItemCount();
        }
        if (hasPreferredPlaybackRate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 22, 53) + Float.floatToIntBits(getPreferredPlaybackRate());
        }
        if (getSupportedPlaybackSessionTypesCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 23, 53) + getSupportedPlaybackSessionTypesList().hashCode();
        }
        if (getCurrentPlaybackSessionTypesCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 24, 53) + getCurrentPlaybackSessionTypesList().hashCode();
        }
        if (hasPlaybackSessionIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 25, 53) + getPlaybackSessionIdentifier().hashCode();
        }
        if (hasCurrentQueueEndAction()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 26, 53) + this.currentQueueEndAction_;
        }
        if (getSupportedQueueEndActionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 27, 53) + this.supportedQueueEndActions_.hashCode();
        }
        if (hasDisabledReason()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 28, 53) + this.disabledReason_;
        }
        if (getSupportedPlaybackSessionIdentifiersCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 29, 53) + getSupportedPlaybackSessionIdentifiersList().hashCode();
        }
        if (hasProactiveCommandOptions()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 30, 53) + getProactiveCommandOptions().hashCode();
        }
        if (hasVocalsControlActive()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 31, 53) + C17949K.m23277b(getVocalsControlActive());
        }
        if (hasVocalsControlLevel()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 32, 53) + Float.floatToIntBits(getVocalsControlLevel());
        }
        if (hasVocalsControlMaxLevel()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 33, 53) + Float.floatToIntBits(getVocalsControlMaxLevel());
        }
        if (hasVocalsControlMinLevel()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 34, 53) + Float.floatToIntBits(getVocalsControlMinLevel());
        }
        if (hasVocalsControlContinuous()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 35, 53) + C17949K.m23277b(getVocalsControlContinuous());
        }
        if (hasSleepTimerTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 36, 53) + C17949K.m23278c(Double.doubleToLongBits(getSleepTimerTime()));
        }
        if (hasSleepTimerStopMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 38, 53) + this.sleepTimerStopMode_;
        }
        if (hasSleepTimerFireDate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 39, 53) + C17949K.m23278c(Double.doubleToLongBits(getSleepTimerFireDate()));
        }
        if (hasTailInsertionContentItemID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 40, 53) + getTailInsertionContentItemID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable;
        fVar.m23256c(CommandInfoProtobuf.class, Builder.class);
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
        if (!hasProactiveCommandOptions() || getProactiveCommandOptions().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new CommandInfoProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.command_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23602x(2, this.enabled_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.active_);
        }
        for (int i10 = 0; i10 < this.preferredInterval_.size(); i10++) {
            C18009r c18009r = (C18009r) this.preferredInterval_;
            c18009r.m23980f(i10);
            abstractC17995k.m23580B(4, c18009r.f57950b[i10]);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.localizedTitle_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.m23585G(this.minimumRating_, 6);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.m23585G(this.maximumRating_, 7);
        }
        for (int i11 = 0; i11 < this.supportedRate_.size(); i11++) {
            C17939F c17939f = (C17939F) this.supportedRate_;
            c17939f.m23217f(i11);
            abstractC17995k.m23585G(c17939f.f57149b[i11], 8);
        }
        if ((this.bitField0_ & 16) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.localizedShortTitle_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23586H(10, this.repeatMode_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC17995k.mo23586H(11, this.shuffleMode_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.mo23586H(12, this.presentationStyle_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC17995k.mo23586H(13, this.skipInterval_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC17995k.mo23586H(14, this.numAvailableSkips_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC17995k.mo23586H(15, this.skipFrequency_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC17995k.mo23586H(16, this.canScrub_);
        }
        for (int i12 = 0; i12 < this.supportedPlaybackQueueTypes_.size(); i12++) {
            abstractC17995k.mo23586H(17, ((C17947J) this.supportedPlaybackQueueTypes_).m23275g(i12));
        }
        for (int i13 = 0; i13 < this.supportedCustomQueueIdentifier_.size(); i13++) {
            AbstractC17945I.writeString(abstractC17995k, 18, this.supportedCustomQueueIdentifier_.mo23335C(i13));
        }
        for (int i14 = 0; i14 < this.supportedInsertionPositions_.size(); i14++) {
            abstractC17995k.mo23586H(19, ((C17947J) this.supportedInsertionPositions_).m23275g(i14));
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC17995k.mo23586H(21, this.upNextItemCount_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC17995k.m23585G(this.preferredPlaybackRate_, 22);
        }
        for (int i15 = 0; i15 < this.supportedPlaybackSessionTypes_.size(); i15++) {
            AbstractC17945I.writeString(abstractC17995k, 23, this.supportedPlaybackSessionTypes_.mo23335C(i15));
        }
        for (int i16 = 0; i16 < this.currentPlaybackSessionTypes_.size(); i16++) {
            AbstractC17945I.writeString(abstractC17995k, 24, this.currentPlaybackSessionTypes_.mo23335C(i16));
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 25, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC17995k.mo23586H(26, this.currentQueueEndAction_);
        }
        for (int i17 = 0; i17 < this.supportedQueueEndActions_.size(); i17++) {
            abstractC17995k.mo23586H(27, this.supportedQueueEndActions_.get(i17).intValue());
        }
        if ((this.bitField0_ & 262144) != 0) {
            abstractC17995k.mo23586H(28, this.disabledReason_);
        }
        for (int i18 = 0; i18 < this.supportedPlaybackSessionIdentifiers_.size(); i18++) {
            abstractC17995k.mo23588J(29, this.supportedPlaybackSessionIdentifiers_.get(i18));
        }
        if ((this.bitField0_ & 524288) != 0) {
            abstractC17995k.mo23588J(30, getProactiveCommandOptions());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            abstractC17995k.mo23602x(31, this.vocalsControlActive_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            abstractC17995k.m23585G(this.vocalsControlLevel_, 32);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            abstractC17995k.m23585G(this.vocalsControlMaxLevel_, 33);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            abstractC17995k.m23585G(this.vocalsControlMinLevel_, 34);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            abstractC17995k.mo23602x(35, this.vocalsControlContinuous_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            abstractC17995k.m23580B(36, this.sleepTimerTime_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            abstractC17995k.mo23586H(38, this.sleepTimerStopMode_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            abstractC17995k.m23580B(39, this.sleepTimerFireDate_);
        }
        if ((this.bitField0_ & 268435456) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 40, this.tailInsertionContentItemID_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private CommandInfoProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static CommandInfoProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public InterfaceC18020w0 getCurrentPlaybackSessionTypesList() {
        return this.currentPlaybackSessionTypes_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public InterfaceC18020w0 getSupportedCustomQueueIdentifierList() {
        return this.supportedCustomQueueIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public InterfaceC18020w0 getSupportedPlaybackSessionTypesList() {
        return this.supportedPlaybackSessionTypes_;
    }

    public static CommandInfoProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public CommandInfoProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CommandInfoProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static CommandInfoProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static CommandInfoProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static CommandInfoProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static CommandInfoProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (CommandInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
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
        this.preferredInterval_ = AbstractC17945I.emptyDoubleList();
        this.localizedTitle_ = "";
        this.localizedShortTitle_ = "";
        this.supportedRate_ = AbstractC17945I.emptyFloatList();
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.supportedPlaybackQueueTypes_ = AbstractC17945I.emptyIntList();
        C17959P c17959p = C17959P.f57279c;
        this.supportedCustomQueueIdentifier_ = c17959p;
        this.supportedInsertionPositions_ = AbstractC17945I.emptyIntList();
        this.supportedPlaybackSessionTypes_ = c17959p;
        this.currentPlaybackSessionTypes_ = c17959p;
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
