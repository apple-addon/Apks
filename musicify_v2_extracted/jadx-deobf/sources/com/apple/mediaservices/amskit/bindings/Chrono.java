package com.apple.mediaservices.amskit.bindings;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import p169Hj.C2035a;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"<chrono>", "AMSKit/Core/Time/Clock.hpp"})
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\bH\u0083 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\bH\u0083 ¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono;", "", "<init>", "()V", "toMilliseconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "nano", "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "toSeconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "time", "Minutes", "Milliseconds", "NanoSeconds", "Seconds", "TimePoint", "FloatSec", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Chrono {
    public static final Chrono INSTANCE = new Chrono();

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::chrono::nanoseconds"})
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0086 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toMilliseconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "toSeconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "toInstant", "Ljava/time/Instant;", "count", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class NanoSeconds extends Pointer {
        public final native long count();

        public final Instant toInstant() {
            Instant instantOfEpochSecond = Instant.ofEpochSecond(toSeconds().count());
            C19981l.m26524f(instantOfEpochSecond, "ofEpochSecond(...)");
            return instantOfEpochSecond;
        }

        public final Milliseconds toMilliseconds() {
            return Chrono.INSTANCE.toMilliseconds(this);
        }

        public final Seconds toSeconds() {
            return Chrono.INSTANCE.toSeconds(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002)(B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0002\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0002\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u000f¢\u0006\u0004\b\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0003J\u001a\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u0012\u0010\tJ\u001c\u0010\u0015\u001a\u00020\u00142\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0083 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0083 ¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010'¨\u0006*"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Ljava/time/Instant;", "instant", "(Ljava/time/Instant;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "duration", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V", "Ljava/util/Date;", "date", "(Ljava/util/Date;)V", "LHj/a;", "(JLkotlin/jvm/internal/g;)V", "", "allocate", "other", "", "isEqual", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z", "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "timeSinceEpoch", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toMs", "()J", "toSeconds", "toInstant", "()Ljava/time/Instant;", "toDate", "()Ljava/util/Date;", "Companion", "Optional", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::chrono::system_clock::time_point"})
    public static final class TimePoint extends Pointer {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u0013*\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;", "", "<init>", "()V", "", "ms", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "fromMilliseconds", "(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "s", "fromSeconds", "Ljava/time/Instant;", "instant", "fromInstant", "(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "LHj/a;", "connectionStartTime", "fromDuration-LRDsOJo", "fromDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "toOptional$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "toOptional", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: renamed from: fromDuration-LRDsOJo, reason: not valid java name */
            public final TimePoint m32513fromDurationLRDsOJo(long connectionStartTime) {
                return fromMilliseconds(C2035a.m3373n(connectionStartTime));
            }

            public final TimePoint fromInstant(Instant instant) {
                C19981l.m26525g(instant, "instant");
                return TimePoint.INSTANCE.fromMilliseconds(instant.toEpochMilli());
            }

            public final TimePoint fromMilliseconds(long ms) {
                return new TimePoint(new Milliseconds(ms));
            }

            public final TimePoint fromSeconds(long s10) {
                return new TimePoint(new Seconds(s10));
            }

            public final Optional toOptional$AMSKit_fullRelease(TimePoint timePoint) {
                return new Optional(timePoint);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Namespace("")
        @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\t\u0010\b\u001a\u00020\u0003H\u0083 J\t\u0010\t\u001a\u00020\nH\u0083 J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "Lorg/bytedeco/javacpp/Pointer;", "time", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "allocate", "", "value", "hasValue", "", "get", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        @Name({"std::optional<AMSCore::TimePoint>"})
        public static final class Optional extends Pointer {
            public Optional(TimePoint timePoint) {
                if (timePoint != null) {
                    allocate(timePoint);
                } else {
                    allocate();
                }
            }

            private final native void allocate();

            private final native void allocate(@ByVal TimePoint time);

            @ByVal
            @Name({"has_value"})
            private final native boolean hasValue();

            @ByVal
            private final native TimePoint value();

            public final TimePoint get() {
                if (hasValue()) {
                    return value();
                }
                return null;
            }
        }

        public /* synthetic */ TimePoint(long j10, C19976g c19976g) {
            this(j10);
        }

        private final native void allocate();

        private final native void allocate(@ByVal Milliseconds duration);

        private final native void allocate(@ByVal Seconds duration);

        /* JADX INFO: renamed from: fromDuration-LRDsOJo, reason: not valid java name */
        public static final TimePoint m32512fromDurationLRDsOJo(long j10) {
            return INSTANCE.m32513fromDurationLRDsOJo(j10);
        }

        public static final TimePoint fromInstant(Instant instant) {
            return INSTANCE.fromInstant(instant);
        }

        public static final TimePoint fromMilliseconds(long j10) {
            return INSTANCE.fromMilliseconds(j10);
        }

        public static final TimePoint fromSeconds(long j10) {
            return INSTANCE.fromSeconds(j10);
        }

        @Cast({"bool"})
        @Name({"operator=="})
        private final native boolean isEqual(@ByRef TimePoint other);

        @ByVal
        @Name({"time_since_epoch"})
        private final native NanoSeconds timeSinceEpoch();

        @Override // org.bytedeco.javacpp.Pointer
        public boolean equals(Object other) {
            if (other instanceof TimePoint) {
                return isEqual((TimePoint) other);
            }
            return false;
        }

        @Override // org.bytedeco.javacpp.Pointer
        public int hashCode() {
            return Long.valueOf(timeSinceEpoch().count()).hashCode();
        }

        public final Date toDate() throws Exception {
            NanoSeconds nanoSecondsTimeSinceEpoch = timeSinceEpoch();
            try {
                Date date = new Date(nanoSecondsTimeSinceEpoch.toMilliseconds().count());
                nanoSecondsTimeSinceEpoch.close();
                return date;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(nanoSecondsTimeSinceEpoch, th2);
                    throw th3;
                }
            }
        }

        public final Instant toInstant() {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(toMs());
            C19981l.m26524f(instantOfEpochMilli, "ofEpochMilli(...)");
            return instantOfEpochMilli;
        }

        public final long toMs() {
            return timeSinceEpoch().toMilliseconds().count();
        }

        public final long toSeconds() {
            return timeSinceEpoch().toSeconds().count();
        }

        public TimePoint() {
            allocate();
        }

        public TimePoint(Instant instant) {
            C19981l.m26525g(instant, "instant");
            allocate(new Seconds(instant.getEpochSecond()));
        }

        public TimePoint(Milliseconds duration) {
            C19981l.m26525g(duration, "duration");
            allocate(duration);
        }

        public TimePoint(Seconds duration) {
            C19981l.m26525g(duration, "duration");
            allocate(duration);
        }

        private TimePoint(long j10) {
            this(new Milliseconds(C2035a.m3373n(j10)));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TimePoint(Date date) {
            this(new Milliseconds(date.getTime()));
            C19981l.m26525g(date, "date");
        }
    }

    private Chrono() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"std::chrono::duration_cast<std::chrono::milliseconds>"})
    public final native Milliseconds toMilliseconds(@ByVal FloatSec nano);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"std::chrono::duration_cast<std::chrono::milliseconds>"})
    public final native Milliseconds toMilliseconds(@ByVal NanoSeconds nano);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"std::chrono::duration_cast<std::chrono::seconds>"})
    public final native Seconds toSeconds(@ByVal FloatSec time);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"std::chrono::duration_cast<std::chrono::seconds>"})
    public final native Seconds toSeconds(@ByVal NanoSeconds nano);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0086 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u0006H\u0086 J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "Lorg/bytedeco/javacpp/Pointer;", "seconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "allocate", "", "toSeconds", "", "toMilli", "toInstant", "Ljava/time/Instant;", "toDuration", "Ljava/time/Duration;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::FloatSec"})
    public static final class FloatSec extends Pointer {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;", "", "<init>", "()V", "fromInstant", "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "instant", "Ljava/time/Instant;", "fromSeconds", "seconds", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final FloatSec fromInstant(Instant instant) {
                C19981l.m26525g(instant, "instant");
                return new FloatSec(new Milliseconds(instant.toEpochMilli()));
            }

            public final FloatSec fromSeconds(long seconds) {
                return new FloatSec(new Seconds(seconds));
            }

            private Companion() {
            }
        }

        public FloatSec(Seconds seconds) {
            C19981l.m26525g(seconds, "seconds");
            allocate(seconds);
        }

        public static final FloatSec fromInstant(Instant instant) {
            return INSTANCE.fromInstant(instant);
        }

        public static final FloatSec fromSeconds(long j10) {
            return INSTANCE.fromSeconds(j10);
        }

        public final native void allocate(@ByVal Milliseconds seconds);

        public final native void allocate(@ByVal Seconds seconds);

        public final Duration toDuration() {
            Duration durationOfMillis = Duration.ofMillis(toMilli());
            C19981l.m26524f(durationOfMillis, "ofMillis(...)");
            return durationOfMillis;
        }

        public final Instant toInstant() {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(toMilli());
            C19981l.m26524f(instantOfEpochMilli, "ofEpochMilli(...)");
            return instantOfEpochMilli;
        }

        public final long toMilli() {
            return Chrono.INSTANCE.toMilliseconds(this).count();
        }

        public final long toSeconds() {
            return Chrono.INSTANCE.toSeconds(this).count();
        }

        public FloatSec(Milliseconds seconds) {
            C19981l.m26525g(seconds, "seconds");
            allocate(seconds);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::chrono::milliseconds"})
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "time", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Milliseconds extends Pointer {
        public Milliseconds() {
            allocate();
        }

        private final native void allocate();

        private final native void allocate(long time);

        public final native long count();

        public Milliseconds(long j10) {
            allocate(j10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::chrono::minutes"})
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "time", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Minutes extends Pointer {
        public Minutes() {
            allocate();
        }

        private final native void allocate();

        private final native void allocate(long time);

        public final native long count();

        public Minutes(long j10) {
            allocate(j10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::chrono::seconds"})
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "seconds", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Seconds extends Pointer {
        public Seconds() {
            allocate();
        }

        private final native void allocate();

        private final native void allocate(@ByVal long seconds);

        public final native long count();

        public Seconds(long j10) {
            allocate(j10);
        }
    }
}
