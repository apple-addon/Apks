package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.StdVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsAgent.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsAgent {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsAgent"})
    public static class LyricsAgentNative extends Pointer {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a Alias;
            public static final a Family;
            public static final a Full;
            public static final a Given;
            public static final a None;
            public static final a Other;

            static {
                a aVar = new a("None", 0);
                None = aVar;
                a aVar2 = new a("Full", 1);
                Full = aVar2;
                a aVar3 = new a("Family", 2);
                Family = aVar3;
                a aVar4 = new a("Given", 3);
                Given = aVar4;
                a aVar5 = new a("Alias", 4);
                Alias = aVar5;
                a aVar6 = new a("Other", 5);
                Other = aVar6;
                $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            private static final /* synthetic */ b[] $VALUES;
            public static final b Character;
            public static final b Group;
            public static final b None;
            public static final b Organization;
            public static final b Other;
            public static final b Person;

            static {
                b bVar = new b("None", 0);
                None = bVar;
                b bVar2 = new b("Person", 1);
                Person = bVar2;
                b bVar3 = new b("Character", 2);
                Character = bVar3;
                b bVar4 = new b("Group", 3);
                Group = bVar4;
                b bVar5 = new b("Organization", 4);
                Organization = bVar5;
                b bVar6 = new b("Other", 5);
                Other = bVar6;
                $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
            }

            public b() {
                throw null;
            }

            public static b valueOf(String str) {
                return (b) Enum.valueOf(b.class, str);
            }

            public static b[] values() {
                return (b[]) $VALUES.clone();
            }
        }

        public LyricsAgentNative() {
            allocate();
        }

        private native void allocate();

        @ByVal
        @Name({"getNameTypesAsInts"})
        @StdVector
        private native int[] getNameTypes_();

        @Name({"getName"})
        @StdString
        private native String getName_(@Cast({"LyricsAgent::NameType"}) long j10);

        @Name({"getType"})
        private native long getType_();

        @StdString
        public native String getId();

        public String getName(a aVar) {
            return getName_(aVar.ordinal());
        }

        public a[] getNameTypes() {
            int[] nameTypes_ = getNameTypes_();
            a[] aVarArr = new a[nameTypes_.length];
            for (int i10 = 0; i10 < nameTypes_.length; i10++) {
                aVarArr[i10] = a.values()[nameTypes_[i10]];
            }
            return aVarArr;
        }

        public b getType() {
            return b.values()[(int) getType_()];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsAgent>"})
    @Namespace("")
    public static class LyricsAgentPtr extends Pointer {
        public static LyricsAgentPtr create() {
            return createSharedPtr();
        }

        @ByVal
        @Name({"std::make_shared<LyricsAgent>"})
        @Namespace("")
        private static native LyricsAgentPtr createSharedPtr();

        public native LyricsAgentNative get();
    }
}
