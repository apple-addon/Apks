package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"<chrono>", "AMSKit/Core/Time/Clock.hpp"})
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\bH\u0083 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\bH\u0083 ¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono;", "", "<init>", "()V", "toMilliseconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "nano", "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "toSeconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "time", "Minutes", "Milliseconds", "NanoSeconds", "Seconds", "TimePoint", "FloatSec", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Chrono {
    public static final com.apple.mediaservices.amskit.bindings.Chrono INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0086 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u0006H\u0086 J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "Lorg/bytedeco/javacpp/Pointer;", "seconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "allocate", "", "toSeconds", "", "toMilli", "toInstant", "Ljava/time/Instant;", "toDuration", "Ljava/time/Duration;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::FloatSec"})
    public static final class FloatSec extends org.bytedeco.javacpp.Pointer {
        public static final com.apple.mediaservices.amskit.bindings.Chrono.FloatSec.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;", "", "<init>", "()V", "fromInstant", "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;", "instant", "Ljava/time/Instant;", "fromSeconds", "seconds", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.FloatSec fromInstant(java.time.Instant r4) {
                    r3 = this;
                    java.lang.String r3 = "instant"
                    kotlin.jvm.internal.l.g(r4, r3)
                    com.apple.mediaservices.amskit.bindings.Chrono$FloatSec r3 = new com.apple.mediaservices.amskit.bindings.Chrono$FloatSec
                    com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                    long r1 = r4.toEpochMilli()
                    r0.<init>(r1)
                    r3.<init>(r0)
                    return r3
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.FloatSec fromSeconds(long r2) {
                    r1 = this;
                    com.apple.mediaservices.amskit.bindings.Chrono$FloatSec r1 = new com.apple.mediaservices.amskit.bindings.Chrono$FloatSec
                    com.apple.mediaservices.amskit.bindings.Chrono$Seconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Seconds
                    r0.<init>(r2)
                    r1.<init>(r0)
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.Chrono$FloatSec$Companion r0 = new com.apple.mediaservices.amskit.bindings.Chrono$FloatSec$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.Chrono.FloatSec.Companion = r0
                return
        }

        public FloatSec(com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r2) {
                r1 = this;
                java.lang.String r0 = "seconds"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public FloatSec(com.apple.mediaservices.amskit.bindings.Chrono.Seconds r2) {
                r1 = this;
                java.lang.String r0 = "seconds"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public static final com.apple.mediaservices.amskit.bindings.Chrono.FloatSec fromInstant(java.time.Instant r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$FloatSec$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.FloatSec.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$FloatSec r1 = r0.fromInstant(r1)
                return r1
        }

        public static final com.apple.mediaservices.amskit.bindings.Chrono.FloatSec fromSeconds(long r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$FloatSec$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.FloatSec.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$FloatSec r1 = r0.fromSeconds(r1)
                return r1
        }

        public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r1);

        public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Seconds r1);

        public final java.time.Duration toDuration() {
                r2 = this;
                long r0 = r2.toMilli()
                java.time.Duration r2 = java.time.Duration.ofMillis(r0)
                java.lang.String r0 = "ofMillis(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        public final java.time.Instant toInstant() {
                r2 = this;
                long r0 = r2.toMilli()
                java.time.Instant r2 = java.time.Instant.ofEpochMilli(r0)
                java.lang.String r0 = "ofEpochMilli(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        public final long toMilli() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono r0 = com.apple.mediaservices.amskit.bindings.Chrono.INSTANCE
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r2 = com.apple.mediaservices.amskit.bindings.Chrono.access$toMilliseconds(r0, r2)
                long r0 = r2.count()
                return r0
        }

        public final long toSeconds() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono r0 = com.apple.mediaservices.amskit.bindings.Chrono.INSTANCE
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r2 = com.apple.mediaservices.amskit.bindings.Chrono.access$toSeconds(r0, r2)
                long r0 = r2.count()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::milliseconds"})
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "time", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Milliseconds extends org.bytedeco.javacpp.Pointer {
        public Milliseconds() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public Milliseconds(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private final native void allocate();

        private final native void allocate(long r1);

        public final native long count();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::minutes"})
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "time", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Minutes extends org.bytedeco.javacpp.Pointer {
        public Minutes() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public Minutes(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private final native void allocate();

        private final native void allocate(long r1);

        public final native long count();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::nanoseconds"})
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0086 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toMilliseconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "toSeconds", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "toInstant", "Ljava/time/Instant;", "count", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NanoSeconds extends org.bytedeco.javacpp.Pointer {
        public NanoSeconds() {
                r0 = this;
                r0.<init>()
                return
        }

        public final native long count();

        public final java.time.Instant toInstant() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r2 = r2.toSeconds()
                long r0 = r2.count()
                java.time.Instant r2 = java.time.Instant.ofEpochSecond(r0)
                java.lang.String r0 = "ofEpochSecond(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        public final com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds toMilliseconds() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.Chrono r0 = com.apple.mediaservices.amskit.bindings.Chrono.INSTANCE
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r1 = com.apple.mediaservices.amskit.bindings.Chrono.access$toMilliseconds(r0, r1)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.Chrono.Seconds toSeconds() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.Chrono r0 = com.apple.mediaservices.amskit.bindings.Chrono.INSTANCE
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r1 = com.apple.mediaservices.amskit.bindings.Chrono.access$toSeconds(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::seconds"})
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "seconds", "", "(J)V", "allocate", "", "count", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Seconds extends org.bytedeco.javacpp.Pointer {
        public Seconds() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public Seconds(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private final native void allocate();

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal long r1);

        public final native long count();
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002)(B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0002\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0002\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u000f¢\u0006\u0004\b\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0003J\u001a\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u0012\u0010\tJ\u001c\u0010\u0015\u001a\u00020\u00142\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0083 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0083 ¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Ljava/time/Instant;", "instant", "(Ljava/time/Instant;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "duration", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V", "Ljava/util/Date;", "date", "(Ljava/util/Date;)V", "LHj/a;", "(JLkotlin/jvm/internal/g;)V", "", "allocate", "other", "", "isEqual", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z", "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "timeSinceEpoch", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toMs", "()J", "toSeconds", "toInstant", "()Ljava/time/Instant;", "toDate", "()Ljava/util/Date;", "Companion", "Optional", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::system_clock::time_point"})
    public static final class TimePoint extends org.bytedeco.javacpp.Pointer {
        public static final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u0013*\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;", "", "<init>", "()V", "", "ms", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "fromMilliseconds", "(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "s", "fromSeconds", "Ljava/time/Instant;", "instant", "fromInstant", "(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "LHj/a;", "connectionStartTime", "fromDuration-LRDsOJo", "fromDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "toOptional$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "toOptional", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* JADX INFO: renamed from: fromDuration-LRDsOJo, reason: not valid java name */
            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint m208fromDurationLRDsOJo(long r1) {
                    r0 = this;
                    long r1 = Hj.a.n(r1)
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = r0.fromMilliseconds(r1)
                    return r0
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromInstant(java.time.Instant r3) {
                    r2 = this;
                    java.lang.String r2 = "instant"
                    kotlin.jvm.internal.l.g(r3, r2)
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r2 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
                    long r0 = r3.toEpochMilli()
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r2 = r2.fromMilliseconds(r0)
                    return r2
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromMilliseconds(long r2) {
                    r1 = this;
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
                    com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                    r0.<init>(r2)
                    r1.<init>(r0)
                    return r1
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromSeconds(long r2) {
                    r1 = this;
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
                    com.apple.mediaservices.amskit.bindings.Chrono$Seconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Seconds
                    r0.<init>(r2)
                    r1.<init>(r0)
                    return r1
            }

            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional toOptional$AMSKit_fullRelease(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional
                    r0.<init>(r1)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @org.bytedeco.javacpp.annotation.Namespace("")
        @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\t\u0010\b\u001a\u00020\u0003H\u0083 J\t\u0010\t\u001a\u00020\nH\u0083 J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "Lorg/bytedeco/javacpp/Pointer;", "time", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "allocate", "", "value", "hasValue", "", "get", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @org.bytedeco.javacpp.annotation.Name({"std::optional<AMSCore::TimePoint>"})
        public static final class Optional extends org.bytedeco.javacpp.Pointer {
            public Optional(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1) {
                    r0 = this;
                    r0.<init>()
                    if (r1 == 0) goto L9
                    r0.allocate(r1)
                    return
                L9:
                    r0.allocate()
                    return
            }

            private final native void allocate();

            private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

            @org.bytedeco.javacpp.annotation.ByVal
            @org.bytedeco.javacpp.annotation.Name({"has_value"})
            private final native boolean hasValue();

            @org.bytedeco.javacpp.annotation.ByVal
            private final native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint value();

            public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint get() {
                    r1 = this;
                    boolean r0 = r1.hasValue()
                    if (r0 != 0) goto L8
                    r1 = 0
                    return r1
                L8:
                    com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r1.value()
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion = r0
                return
        }

        public TimePoint() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private TimePoint(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                long r2 = Hj.a.n(r2)
                r0.<init>(r2)
                r1.<init>(r0)
                return
        }

        public /* synthetic */ TimePoint(long r1, kotlin.jvm.internal.C5263g r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public TimePoint(com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r2) {
                r1 = this;
                java.lang.String r0 = "duration"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public TimePoint(com.apple.mediaservices.amskit.bindings.Chrono.Seconds r2) {
                r1 = this;
                java.lang.String r0 = "duration"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public TimePoint(java.time.Instant r4) {
                r3 = this;
                java.lang.String r0 = "instant"
                kotlin.jvm.internal.l.g(r4, r0)
                r3.<init>()
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Seconds
                long r1 = r4.getEpochSecond()
                r0.<init>(r1)
                r3.allocate(r0)
                return
        }

        public TimePoint(java.util.Date r4) {
                r3 = this;
                java.lang.String r0 = "date"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                long r1 = r4.getTime()
                r0.<init>(r1)
                r3.<init>(r0)
                return
        }

        private final native void allocate();

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r1);

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Seconds r1);

        /* JADX INFO: renamed from: fromDuration-LRDsOJo, reason: not valid java name */
        public static final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint m207fromDurationLRDsOJo(long r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r0.m208fromDurationLRDsOJo(r1)
                return r1
        }

        public static final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromInstant(java.time.Instant r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r0.fromInstant(r1)
                return r1
        }

        public static final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromMilliseconds(long r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r0.fromMilliseconds(r1)
                return r1
        }

        public static final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint fromSeconds(long r1) {
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r0.fromSeconds(r1)
                return r1
        }

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        @org.bytedeco.javacpp.annotation.Name({"operator=="})
        private final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"time_since_epoch"})
        private final native com.apple.mediaservices.amskit.bindings.Chrono.NanoSeconds timeSinceEpoch();

        @Override // org.bytedeco.javacpp.Pointer
        public boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Chrono.TimePoint
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r2 = (com.apple.mediaservices.amskit.bindings.Chrono.TimePoint) r2
                boolean r1 = r1.isEqual(r2)
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public int hashCode() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$NanoSeconds r2 = r2.timeSinceEpoch()
                long r0 = r2.count()
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                int r2 = r2.hashCode()
                return r2
        }

        public final java.util.Date toDate() {
                r3 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$NanoSeconds r3 = r3.timeSinceEpoch()
                java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L15
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r1 = r3.toMilliseconds()     // Catch: java.lang.Throwable -> L15
                long r1 = r1.count()     // Catch: java.lang.Throwable -> L15
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L15
                r3.close()
                return r0
            L15:
                r0 = move-exception
                throw r0     // Catch: java.lang.Throwable -> L17
            L17:
                r1 = move-exception
                N5.b0.b(r3, r0)
                throw r1
        }

        public final java.time.Instant toInstant() {
                r2 = this;
                long r0 = r2.toMs()
                java.time.Instant r2 = java.time.Instant.ofEpochMilli(r0)
                java.lang.String r0 = "ofEpochMilli(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        public final long toMs() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$NanoSeconds r2 = r2.timeSinceEpoch()
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r2 = r2.toMilliseconds()
                long r0 = r2.count()
                return r0
        }

        public final long toSeconds() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.Chrono$NanoSeconds r2 = r2.timeSinceEpoch()
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r2 = r2.toSeconds()
                long r0 = r2.count()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Chrono r0 = new com.apple.mediaservices.amskit.bindings.Chrono
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.Chrono.INSTANCE = r0
            return
    }

    private Chrono() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds access$toMilliseconds(com.apple.mediaservices.amskit.bindings.Chrono r0, com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1) {
            com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = r0.toMilliseconds(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds access$toMilliseconds(com.apple.mediaservices.amskit.bindings.Chrono r0, com.apple.mediaservices.amskit.bindings.Chrono.NanoSeconds r1) {
            com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r0 = r0.toMilliseconds(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Chrono.Seconds access$toSeconds(com.apple.mediaservices.amskit.bindings.Chrono r0, com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1) {
            com.apple.mediaservices.amskit.bindings.Chrono$Seconds r0 = r0.toSeconds(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Chrono.Seconds access$toSeconds(com.apple.mediaservices.amskit.bindings.Chrono r0, com.apple.mediaservices.amskit.bindings.Chrono.NanoSeconds r1) {
            com.apple.mediaservices.amskit.bindings.Chrono$Seconds r0 = r0.toSeconds(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::duration_cast<std::chrono::milliseconds>"})
    private final native com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds toMilliseconds(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::duration_cast<std::chrono::milliseconds>"})
    private final native com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds toMilliseconds(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.NanoSeconds r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::duration_cast<std::chrono::seconds>"})
    private final native com.apple.mediaservices.amskit.bindings.Chrono.Seconds toSeconds(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"std::chrono::duration_cast<std::chrono::seconds>"})
    private final native com.apple.mediaservices.amskit.bindings.Chrono.Seconds toSeconds(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.NanoSeconds r1);
}
