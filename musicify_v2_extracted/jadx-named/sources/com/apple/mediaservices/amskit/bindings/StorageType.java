package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p150H.C1787a;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\t\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType;", "", "annotation", "", "getAnnotation", "()Ljava/lang/String;", "isPointer", "", "()Z", "SharedPointer", "UniquePointer", "Value", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface StorageType {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "isPointer", "", "()Z", "annotation", "getAnnotation", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class SharedPointer implements StorageType {
        private final String annotation;
        private final boolean isPointer;
        private final String name;

        public SharedPointer(String name) {
            C19981l.m26525g(name, "name");
            this.name = name;
            this.isPointer = true;
            this.annotation = C1364j.m2297c("@SharedPtr(\"", name, "\")");
        }

        public static /* synthetic */ SharedPointer copy$default(SharedPointer sharedPointer, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = sharedPointer.name;
            }
            return sharedPointer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final SharedPointer copy(String name) {
            C19981l.m26525g(name, "name");
            return new SharedPointer(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SharedPointer) && C19981l.m26521c(this.name, ((SharedPointer) other).name);
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public String getAnnotation() {
            return this.annotation;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        /* JADX INFO: renamed from: isPointer, reason: from getter */
        public boolean getIsPointer() {
            return this.isPointer;
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("SharedPointer(name="), this.name, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "isPointer", "", "()Z", "annotation", "getAnnotation", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class UniquePointer implements StorageType {
        private final boolean isPointer;
        private final String name;

        public UniquePointer(String name) {
            C19981l.m26525g(name, "name");
            this.name = name;
            this.isPointer = true;
        }

        public static /* synthetic */ UniquePointer copy$default(UniquePointer uniquePointer, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uniquePointer.name;
            }
            return uniquePointer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final UniquePointer copy(String name) {
            C19981l.m26525g(name, "name");
            return new UniquePointer(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UniquePointer) && C19981l.m26521c(this.name, ((UniquePointer) other).name);
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public String getAnnotation() {
            return C2446B.m3847a(new StringBuilder("@UniquePtr(\""), this.name, "\")");
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        /* JADX INFO: renamed from: isPointer, reason: from getter */
        public boolean getIsPointer() {
            return this.isPointer;
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("UniquePointer(name="), this.name, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "<init>", "()V", "isPointer", "", "()Z", "annotation", "", "getAnnotation", "()Ljava/lang/String;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Value implements StorageType {
        public static final Value INSTANCE = new Value();
        private static final boolean isPointer = false;

        private Value() {
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public String getAnnotation() {
            return "";
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        /* JADX INFO: renamed from: isPointer */
        public boolean getIsPointer() {
            return isPointer;
        }
    }

    String getAnnotation();

    /* JADX INFO: renamed from: isPointer */
    boolean getIsPointer();
}
