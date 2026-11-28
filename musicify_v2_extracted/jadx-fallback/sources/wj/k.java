package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum k extends java.lang.Enum<wj.k> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ wj.k[] $VALUES = null;
    public static final wj.k AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE = null;
    public static final wj.k CANNOT_COMPUTE_ERASED_BOUND = null;
    public static final wj.k CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER = null;
    public static final wj.k CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME = null;
    public static final wj.k CYCLIC_SUPERTYPES = null;
    public static final wj.k CYCLIC_UPPER_BOUNDS = null;
    public static final wj.k DONT_CARE = null;
    public static final wj.k EMPTY_CALLABLE_REFERENCE = null;
    public static final wj.k ERROR_CLASS = null;
    public static final wj.k ERROR_CONSTANT_VALUE = null;
    public static final wj.k ERROR_DATA_FLOW_TYPE = null;
    public static final wj.k ERROR_ENUM_TYPE = null;
    public static final wj.k ERROR_EXPECTED_TYPE = null;
    public static final wj.k ERROR_EXPRESSION_TYPE = null;
    public static final wj.k ERROR_FLEXIBLE_TYPE = null;
    public static final wj.k ERROR_PROPERTY_TYPE = null;
    public static final wj.k ERROR_RAW_TYPE = null;
    public static final wj.k ERROR_RECEIVER_TYPE = null;
    public static final wj.k ERROR_SUPER_TYPE = null;
    public static final wj.k ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT = null;
    public static final wj.k ERROR_TYPE_PARAMETER = null;
    public static final wj.k ERROR_TYPE_PROJECTION = null;
    public static final wj.k ERROR_WHILE_RECONSTRUCTING_BARE_TYPE = null;
    public static final wj.k FUNCTION_PLACEHOLDER_TYPE = null;
    public static final wj.k ILLEGAL_TYPE_RANGE_FOR_DYNAMIC = null;
    public static final wj.k IMPLICIT_RETURN_TYPE_FOR_FUNCTION = null;
    public static final wj.k IMPLICIT_RETURN_TYPE_FOR_PROPERTY = null;
    public static final wj.k IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR = null;
    public static final wj.k INCONSISTENT_SUSPEND_FUNCTION = null;
    public static final wj.k INTERSECTION_OF_ERROR_TYPES = null;
    public static final wj.k KAPT_ERROR_TYPE = null;
    public static final wj.k MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER = null;
    public static final wj.k MISSED_TYPE_FOR_PARAMETER = null;
    public static final wj.k NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT = null;
    public static final wj.k NOT_FOUND_DESCRIPTOR_FOR_CLASS = null;
    public static final wj.k NOT_FOUND_DESCRIPTOR_FOR_FUNCTION = null;
    public static final wj.k NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER = null;
    public static final wj.k NOT_FOUND_FQNAME = null;
    public static final wj.k NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION = null;
    public static final wj.k NOT_FOUND_UNSIGNED_TYPE = null;
    public static final wj.k NO_RECORDED_TYPE = null;
    public static final wj.k NO_TYPE_FOR_LOOP_PARAMETER = null;
    public static final wj.k NO_TYPE_FOR_LOOP_RANGE = null;
    public static final wj.k NO_TYPE_SPECIFIED = null;
    public static final wj.k PARSE_ERROR_ARGUMENT = null;
    public static final wj.k PROHIBITED_DYNAMIC_TYPE = null;
    public static final wj.k RECURSIVE_ANNOTATION_TYPE = null;
    public static final wj.k RECURSIVE_TYPE = null;
    public static final wj.k RECURSIVE_TYPE_ALIAS = null;
    public static final wj.k RESOLUTION_ERROR_TYPE = null;
    public static final wj.k RETURN_NOT_ALLOWED = null;
    public static final wj.k RETURN_TYPE = null;
    public static final wj.k RETURN_TYPE_FOR_CONSTRUCTOR = null;
    public static final wj.k RETURN_TYPE_FOR_FUNCTION = null;
    public static final wj.k RETURN_TYPE_FOR_PROPERTY = null;
    public static final wj.k STAR_PROJECTION_IN_CALL = null;
    public static final wj.k STUB_TYPE = null;
    public static final wj.k SUPER_TYPE_FOR_ERROR_TYPE = null;
    public static final wj.k SYNTHETIC_ELEMENT_ERROR_TYPE = null;
    public static final wj.k TYPE_FOR_COMPILER_EXCEPTION = null;
    public static final wj.k TYPE_FOR_DELEGATION = null;
    public static final wj.k TYPE_FOR_ERROR_TYPE_CONSTRUCTOR = null;
    public static final wj.k TYPE_FOR_GENERATED_ERROR_EXPRESSION = null;
    public static final wj.k TYPE_FOR_RESULT = null;
    public static final wj.k TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS = null;
    public static final wj.k UNABLE_TO_SUBSTITUTE_TYPE = null;
    public static final wj.k UNAVAILABLE_TYPE_FOR_DECLARATION = null;
    public static final wj.k UNEXPECTED_FLEXIBLE_TYPE_ID = null;
    public static final wj.k UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE = null;
    public static final wj.k UNINFERRED_LAMBDA_PARAMETER_TYPE = null;
    public static final wj.k UNINFERRED_TYPE_VARIABLE = null;
    public static final wj.k UNIT_RETURN_TYPE_FOR_INC_DEC = null;
    public static final wj.k UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT = null;
    public static final wj.k UNKNOWN_TYPE = null;
    public static final wj.k UNMAPPED_ANNOTATION_TARGET_TYPE = null;
    public static final wj.k UNRESOLVED_CLASS_TYPE = null;
    public static final wj.k UNRESOLVED_DECLARATION = null;
    public static final wj.k UNRESOLVED_JAVA_CLASS = null;
    public static final wj.k UNRESOLVED_KCLASS_CONSTANT_VALUE = null;
    public static final wj.k UNRESOLVED_PARCEL_TYPE = null;
    public static final wj.k UNRESOLVED_TYPE = null;
    public static final wj.k UNRESOLVED_TYPE_ALIAS = null;
    public static final wj.k UNRESOLVED_TYPE_PARAMETER_TYPE = null;
    public static final wj.k UNSUPPORTED_CALLABLE_REFERENCE_TYPE = null;
    private final java.lang.String debugMessage;
    private final boolean isUnresolved;

    static {
            wj.k r1 = new wj.k
            java.lang.String r0 = "UNRESOLVED_TYPE"
            r2 = 0
            java.lang.String r3 = "Unresolved type for %s"
            r4 = 1
            r1.<init>(r0, r3, r2, r4)
            wj.k.UNRESOLVED_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "UNRESOLVED_TYPE_PARAMETER_TYPE"
            java.lang.String r5 = "Unresolved type parameter type"
            r0.<init>(r3, r5, r4, r4)
            wj.k.UNRESOLVED_TYPE_PARAMETER_TYPE = r0
            wj.k r3 = new wj.k
            java.lang.String r5 = "Unresolved class %s"
            java.lang.String r6 = "UNRESOLVED_CLASS_TYPE"
            r7 = 2
            r3.<init>(r6, r5, r7, r4)
            wj.k.UNRESOLVED_CLASS_TYPE = r3
            wj.k r5 = new wj.k
            java.lang.String r6 = "Unresolved java class %s"
            java.lang.String r7 = "UNRESOLVED_JAVA_CLASS"
            r8 = 3
            r5.<init>(r7, r6, r8, r4)
            wj.k.UNRESOLVED_JAVA_CLASS = r5
            r6 = r5
            wj.k r5 = new wj.k
            java.lang.String r7 = "Unresolved declaration %s"
            java.lang.String r8 = "UNRESOLVED_DECLARATION"
            r9 = 4
            r5.<init>(r8, r7, r9, r4)
            wj.k.UNRESOLVED_DECLARATION = r5
            r7 = r6
            wj.k r6 = new wj.k
            java.lang.String r8 = "Unresolved type for %s (arrayDimensions=%s)"
            java.lang.String r9 = "UNRESOLVED_KCLASS_CONSTANT_VALUE"
            r10 = 5
            r6.<init>(r9, r8, r10, r4)
            wj.k.UNRESOLVED_KCLASS_CONSTANT_VALUE = r6
            r8 = r7
            wj.k r7 = new wj.k
            java.lang.String r9 = "UNRESOLVED_TYPE_ALIAS"
            r10 = 6
            java.lang.String r11 = "Unresolved type alias %s"
            r7.<init>(r9, r11, r10, r2)
            wj.k.UNRESOLVED_TYPE_ALIAS = r7
            r9 = r8
            wj.k r8 = new wj.k
            java.lang.String r10 = "RETURN_TYPE"
            r11 = 7
            java.lang.String r12 = "Return type for %s cannot be resolved"
            r8.<init>(r10, r12, r11, r2)
            wj.k.RETURN_TYPE = r8
            r10 = r9
            wj.k r9 = new wj.k
            java.lang.String r11 = "RETURN_TYPE_FOR_FUNCTION"
            r12 = 8
            java.lang.String r13 = "Return type for function cannot be resolved"
            r9.<init>(r11, r13, r12, r2)
            wj.k.RETURN_TYPE_FOR_FUNCTION = r9
            r11 = r10
            wj.k r10 = new wj.k
            java.lang.String r12 = "RETURN_TYPE_FOR_PROPERTY"
            r13 = 9
            java.lang.String r14 = "Return type for property %s cannot be resolved"
            r10.<init>(r12, r14, r13, r2)
            wj.k.RETURN_TYPE_FOR_PROPERTY = r10
            r12 = r11
            wj.k r11 = new wj.k
            java.lang.String r13 = "RETURN_TYPE_FOR_CONSTRUCTOR"
            r14 = 10
            java.lang.String r15 = "Return type for constructor %s cannot be resolved"
            r11.<init>(r13, r15, r14, r2)
            wj.k.RETURN_TYPE_FOR_CONSTRUCTOR = r11
            r13 = r12
            wj.k r12 = new wj.k
            java.lang.String r14 = "IMPLICIT_RETURN_TYPE_FOR_FUNCTION"
            r15 = 11
            java.lang.String r4 = "Implicit return type for function %s cannot be resolved"
            r12.<init>(r14, r4, r15, r2)
            wj.k.IMPLICIT_RETURN_TYPE_FOR_FUNCTION = r12
            r4 = r13
            wj.k r13 = new wj.k
            java.lang.String r14 = "IMPLICIT_RETURN_TYPE_FOR_PROPERTY"
            r15 = 12
            r17 = r0
            java.lang.String r0 = "Implicit return type for property %s cannot be resolved"
            r13.<init>(r14, r0, r15, r2)
            wj.k.IMPLICIT_RETURN_TYPE_FOR_PROPERTY = r13
            wj.k r14 = new wj.k
            java.lang.String r0 = "IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR"
            r15 = 13
            r18 = r1
            java.lang.String r1 = "Implicit return type for property accessor %s cannot be resolved"
            r14.<init>(r0, r1, r15, r2)
            wj.k.IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR = r14
            wj.k r15 = new wj.k
            java.lang.String r0 = "ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT"
            r1 = 14
            r19 = r3
            java.lang.String r3 = "%s() return type"
            r15.<init>(r0, r3, r1, r2)
            wj.k.ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT = r15
            wj.k r0 = new wj.k
            java.lang.String r1 = "RECURSIVE_TYPE"
            r3 = 15
            r20 = r4
            java.lang.String r4 = "Recursive type"
            r0.<init>(r1, r4, r3, r2)
            wj.k.RECURSIVE_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "RECURSIVE_TYPE_ALIAS"
            r4 = 16
            r21 = r0
            java.lang.String r0 = "Recursive type alias %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.RECURSIVE_TYPE_ALIAS = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "RECURSIVE_ANNOTATION_TYPE"
            r4 = 17
            r22 = r1
            java.lang.String r1 = "Recursive annotation's type"
            r0.<init>(r3, r1, r4, r2)
            wj.k.RECURSIVE_ANNOTATION_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "CYCLIC_UPPER_BOUNDS"
            r4 = 18
            r23 = r0
            java.lang.String r0 = "Cyclic upper bounds"
            r1.<init>(r3, r0, r4, r2)
            wj.k.CYCLIC_UPPER_BOUNDS = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "CYCLIC_SUPERTYPES"
            r4 = 19
            r24 = r1
            java.lang.String r1 = "Cyclic supertypes"
            r0.<init>(r3, r1, r4, r2)
            wj.k.CYCLIC_SUPERTYPES = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE"
            r4 = 20
            r25 = r0
            java.lang.String r0 = "Cannot infer a lambda context receiver type"
            r1.<init>(r3, r0, r4, r2)
            wj.k.UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "UNINFERRED_LAMBDA_PARAMETER_TYPE"
            r4 = 21
            r26 = r1
            java.lang.String r1 = "Cannot infer a lambda parameter type"
            r0.<init>(r3, r1, r4, r2)
            wj.k.UNINFERRED_LAMBDA_PARAMETER_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "UNINFERRED_TYPE_VARIABLE"
            r4 = 22
            r27 = r0
            java.lang.String r0 = "Cannot infer a type variable %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.UNINFERRED_TYPE_VARIABLE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "RESOLUTION_ERROR_TYPE"
            r4 = 23
            r28 = r1
            java.lang.String r1 = "Resolution error type (%s)"
            r0.<init>(r3, r1, r4, r2)
            wj.k.RESOLUTION_ERROR_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_EXPECTED_TYPE"
            r4 = 24
            r29 = r0
            java.lang.String r0 = "Error expected type"
            r1.<init>(r3, r0, r4, r2)
            wj.k.ERROR_EXPECTED_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "ERROR_DATA_FLOW_TYPE"
            r4 = 25
            r30 = r1
            java.lang.String r1 = "Error type for data flow"
            r0.<init>(r3, r1, r4, r2)
            wj.k.ERROR_DATA_FLOW_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_WHILE_RECONSTRUCTING_BARE_TYPE"
            r4 = 26
            r31 = r0
            java.lang.String r0 = "Failed to reconstruct type %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.ERROR_WHILE_RECONSTRUCTING_BARE_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "UNABLE_TO_SUBSTITUTE_TYPE"
            r4 = 27
            r32 = r1
            java.lang.String r1 = "Unable to substitute type (%s)"
            r0.<init>(r3, r1, r4, r2)
            wj.k.UNABLE_TO_SUBSTITUTE_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "DONT_CARE"
            r4 = 28
            r33 = r0
            java.lang.String r0 = "Special DONT_CARE type"
            r1.<init>(r3, r0, r4, r2)
            wj.k.DONT_CARE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "STUB_TYPE"
            r4 = 29
            r34 = r1
            java.lang.String r1 = "Stub type %s"
            r0.<init>(r3, r1, r4, r2)
            wj.k.STUB_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "FUNCTION_PLACEHOLDER_TYPE"
            r4 = 30
            r35 = r0
            java.lang.String r0 = "Function placeholder type (arguments: %s)"
            r1.<init>(r3, r0, r4, r2)
            wj.k.FUNCTION_PLACEHOLDER_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "TYPE_FOR_RESULT"
            r4 = 31
            r36 = r1
            java.lang.String r1 = "Stubbed 'Result' type"
            r0.<init>(r3, r1, r4, r2)
            wj.k.TYPE_FOR_RESULT = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "TYPE_FOR_COMPILER_EXCEPTION"
            r4 = 32
            r37 = r0
            java.lang.String r0 = "Error type for a compiler exception while analyzing %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.TYPE_FOR_COMPILER_EXCEPTION = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "ERROR_FLEXIBLE_TYPE"
            r4 = 33
            r38 = r1
            java.lang.String r1 = "Error java flexible type with id %s. (%s..%s)"
            r0.<init>(r3, r1, r4, r2)
            wj.k.ERROR_FLEXIBLE_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_RAW_TYPE"
            r4 = 34
            r39 = r0
            java.lang.String r0 = "Error raw type %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.ERROR_RAW_TYPE = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS"
            r4 = 35
            r40 = r1
            java.lang.String r1 = "Inconsistent type %s (parameters.size = %s, arguments.size = %s)"
            r0.<init>(r3, r1, r4, r2)
            wj.k.TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "ILLEGAL_TYPE_RANGE_FOR_DYNAMIC"
            r4 = 36
            r41 = r0
            java.lang.String r0 = "Illegal type range for dynamic type %s..%s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.ILLEGAL_TYPE_RANGE_FOR_DYNAMIC = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER"
            r4 = 37
            r42 = r1
            java.lang.String r1 = "Unknown type parameter %s. Please try recompiling module containing \"%s\""
            r0.<init>(r3, r1, r4, r2)
            wj.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME"
            r4 = 38
            r43 = r0
            java.lang.String r0 = "Couldn't deserialize type parameter %s in %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "INCONSISTENT_SUSPEND_FUNCTION"
            r4 = 39
            r44 = r1
            java.lang.String r1 = "Inconsistent suspend function type in metadata with constructor %s"
            r0.<init>(r3, r1, r4, r2)
            wj.k.INCONSISTENT_SUSPEND_FUNCTION = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "UNEXPECTED_FLEXIBLE_TYPE_ID"
            r4 = 40
            r45 = r0
            java.lang.String r0 = "Unexpected id of a flexible type %s. (%s..%s)"
            r1.<init>(r3, r0, r4, r2)
            wj.k.UNEXPECTED_FLEXIBLE_TYPE_ID = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "UNKNOWN_TYPE"
            r4 = 41
            r46 = r1
            java.lang.String r1 = "Unknown type"
            r0.<init>(r3, r1, r4, r2)
            wj.k.UNKNOWN_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "NO_TYPE_SPECIFIED"
            r4 = 42
            r47 = r0
            java.lang.String r0 = "No type specified for %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.NO_TYPE_SPECIFIED = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "NO_TYPE_FOR_LOOP_RANGE"
            r4 = 43
            r48 = r1
            java.lang.String r1 = "Loop range has no type"
            r0.<init>(r3, r1, r4, r2)
            wj.k.NO_TYPE_FOR_LOOP_RANGE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "NO_TYPE_FOR_LOOP_PARAMETER"
            r4 = 44
            r49 = r0
            java.lang.String r0 = "Loop parameter has no type"
            r1.<init>(r3, r0, r4, r2)
            wj.k.NO_TYPE_FOR_LOOP_PARAMETER = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "MISSED_TYPE_FOR_PARAMETER"
            r4 = 45
            r50 = r1
            java.lang.String r1 = "Missed a type for a value parameter %s"
            r0.<init>(r3, r1, r4, r2)
            wj.k.MISSED_TYPE_FOR_PARAMETER = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER"
            r4 = 46
            r51 = r0
            java.lang.String r0 = "Missed a type argument for a type parameter %s"
            r1.<init>(r3, r0, r4, r2)
            wj.k.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "PARSE_ERROR_ARGUMENT"
            r4 = 47
            r52 = r1
            java.lang.String r1 = "Error type for parse error argument %s"
            r0.<init>(r3, r1, r4, r2)
            wj.k.PARSE_ERROR_ARGUMENT = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "STAR_PROJECTION_IN_CALL"
            r4 = 48
            r53 = r0
            java.lang.String r0 = "Error type for star projection directly passing as a call type argument"
            r1.<init>(r3, r0, r4, r2)
            wj.k.STAR_PROJECTION_IN_CALL = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "PROHIBITED_DYNAMIC_TYPE"
            r4 = 49
            r54 = r1
            java.lang.String r1 = "Dynamic type in a not allowed context"
            r0.<init>(r3, r1, r4, r2)
            wj.k.PROHIBITED_DYNAMIC_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT"
            r4 = 50
            r55 = r0
            java.lang.String r0 = "Not an annotation type %s in the annotation context"
            r1.<init>(r3, r0, r4, r2)
            wj.k.NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "UNIT_RETURN_TYPE_FOR_INC_DEC"
            r4 = 51
            r56 = r1
            java.lang.String r1 = "Unit type returned by inc or dec"
            r0.<init>(r3, r1, r4, r2)
            wj.k.UNIT_RETURN_TYPE_FOR_INC_DEC = r0
            wj.k r1 = new wj.k
            java.lang.String r3 = "RETURN_NOT_ALLOWED"
            r4 = 52
            r57 = r0
            java.lang.String r0 = "Return not allowed"
            r1.<init>(r3, r0, r4, r2)
            wj.k.RETURN_NOT_ALLOWED = r1
            wj.k r0 = new wj.k
            java.lang.String r3 = "Unresolved 'Parcel' type"
            java.lang.String r4 = "UNRESOLVED_PARCEL_TYPE"
            r2 = 53
            r59 = r1
            r1 = 1
            r0.<init>(r4, r3, r2, r1)
            wj.k.UNRESOLVED_PARCEL_TYPE = r0
            wj.k r1 = new wj.k
            java.lang.String r2 = "KAPT_ERROR_TYPE"
            r3 = 54
            java.lang.String r4 = "Kapt error type"
            r16 = r0
            r0 = 0
            r1.<init>(r2, r4, r3, r0)
            wj.k.KAPT_ERROR_TYPE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "SYNTHETIC_ELEMENT_ERROR_TYPE"
            r4 = 55
            r58 = r1
            java.lang.String r1 = "Error type for synthetic element"
            r2.<init>(r3, r1, r4, r0)
            wj.k.SYNTHETIC_ELEMENT_ERROR_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE"
            r4 = 56
            r60 = r2
            java.lang.String r2 = "Error type in ad hoc resolve for lighter classes"
            r1.<init>(r3, r2, r4, r0)
            wj.k.AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "ERROR_EXPRESSION_TYPE"
            r4 = 57
            r61 = r1
            java.lang.String r1 = "Error expression type"
            r2.<init>(r3, r1, r4, r0)
            wj.k.ERROR_EXPRESSION_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_RECEIVER_TYPE"
            r4 = 58
            r62 = r2
            java.lang.String r2 = "Error receiver type for %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.ERROR_RECEIVER_TYPE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "ERROR_CONSTANT_VALUE"
            r4 = 59
            r63 = r1
            java.lang.String r1 = "Error constant value %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.ERROR_CONSTANT_VALUE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "EMPTY_CALLABLE_REFERENCE"
            r4 = 60
            r64 = r2
            java.lang.String r2 = "Empty callable reference"
            r1.<init>(r3, r2, r4, r0)
            wj.k.EMPTY_CALLABLE_REFERENCE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "UNSUPPORTED_CALLABLE_REFERENCE_TYPE"
            r4 = 61
            r65 = r1
            java.lang.String r1 = "Unsupported callable reference type %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.UNSUPPORTED_CALLABLE_REFERENCE_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "TYPE_FOR_DELEGATION"
            r4 = 62
            r66 = r2
            java.lang.String r2 = "Error delegation type for %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.TYPE_FOR_DELEGATION = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "UNAVAILABLE_TYPE_FOR_DECLARATION"
            r4 = 63
            r67 = r1
            java.lang.String r1 = "Type is unavailable for declaration %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.UNAVAILABLE_TYPE_FOR_DECLARATION = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_TYPE_PARAMETER"
            r4 = 64
            r68 = r2
            java.lang.String r2 = "Error type parameter"
            r1.<init>(r3, r2, r4, r0)
            wj.k.ERROR_TYPE_PARAMETER = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "ERROR_TYPE_PROJECTION"
            r4 = 65
            r69 = r1
            java.lang.String r1 = "Error type projection"
            r2.<init>(r3, r1, r4, r0)
            wj.k.ERROR_TYPE_PROJECTION = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_SUPER_TYPE"
            r4 = 66
            r70 = r2
            java.lang.String r2 = "Error super type"
            r1.<init>(r3, r2, r4, r0)
            wj.k.ERROR_SUPER_TYPE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "SUPER_TYPE_FOR_ERROR_TYPE"
            r4 = 67
            r71 = r1
            java.lang.String r1 = "Supertype of error type %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.SUPER_TYPE_FOR_ERROR_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_PROPERTY_TYPE"
            r4 = 68
            r72 = r2
            java.lang.String r2 = "Error property type"
            r1.<init>(r3, r2, r4, r0)
            wj.k.ERROR_PROPERTY_TYPE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "ERROR_CLASS"
            r4 = 69
            r73 = r1
            java.lang.String r1 = "Error class"
            r2.<init>(r3, r1, r4, r0)
            wj.k.ERROR_CLASS = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "TYPE_FOR_ERROR_TYPE_CONSTRUCTOR"
            r4 = 70
            r74 = r2
            java.lang.String r2 = "Type for error type constructor (%s)"
            r1.<init>(r3, r2, r4, r0)
            wj.k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "INTERSECTION_OF_ERROR_TYPES"
            r4 = 71
            r75 = r1
            java.lang.String r1 = "Intersection of error types %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.INTERSECTION_OF_ERROR_TYPES = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "CANNOT_COMPUTE_ERASED_BOUND"
            r4 = 72
            r76 = r2
            java.lang.String r2 = "Cannot compute erased upper bound of a type parameter %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.CANNOT_COMPUTE_ERASED_BOUND = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "NOT_FOUND_UNSIGNED_TYPE"
            r4 = 73
            r77 = r1
            java.lang.String r1 = "Unsigned type %s not found"
            r2.<init>(r3, r1, r4, r0)
            wj.k.NOT_FOUND_UNSIGNED_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "ERROR_ENUM_TYPE"
            r4 = 74
            r78 = r2
            java.lang.String r2 = "Not found the corresponding enum class for given enum entry %s.%s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.ERROR_ENUM_TYPE = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "NO_RECORDED_TYPE"
            r4 = 75
            r79 = r1
            java.lang.String r1 = "Not found recorded type for %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.NO_RECORDED_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "NOT_FOUND_DESCRIPTOR_FOR_FUNCTION"
            r4 = 76
            r80 = r2
            java.lang.String r2 = "Descriptor not found for function %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.NOT_FOUND_DESCRIPTOR_FOR_FUNCTION = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "NOT_FOUND_DESCRIPTOR_FOR_CLASS"
            r4 = 77
            r81 = r1
            java.lang.String r1 = "Cannot build class type, descriptor not found for builder %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.NOT_FOUND_DESCRIPTOR_FOR_CLASS = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER"
            r4 = 78
            r82 = r2
            java.lang.String r2 = "Cannot build type parameter type, descriptor not found for builder %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "UNMAPPED_ANNOTATION_TARGET_TYPE"
            r4 = 79
            r83 = r1
            java.lang.String r1 = "Type for unmapped Java annotation target to Kotlin one"
            r2.<init>(r3, r1, r4, r0)
            wj.k.UNMAPPED_ANNOTATION_TARGET_TYPE = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT"
            r4 = 80
            r84 = r2
            java.lang.String r2 = "Unknown type for an array element of a java annotation argument"
            r1.<init>(r3, r2, r4, r0)
            wj.k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION"
            r4 = 81
            r85 = r1
            java.lang.String r1 = "No fqName for annotation %s"
            r2.<init>(r3, r1, r4, r0)
            wj.k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION = r2
            wj.k r1 = new wj.k
            java.lang.String r3 = "NOT_FOUND_FQNAME"
            r4 = 82
            r86 = r2
            java.lang.String r2 = "No fqName for %s"
            r1.<init>(r3, r2, r4, r0)
            wj.k.NOT_FOUND_FQNAME = r1
            wj.k r2 = new wj.k
            java.lang.String r3 = "TYPE_FOR_GENERATED_ERROR_EXPRESSION"
            r4 = 83
            r87 = r1
            java.lang.String r1 = "Type for generated error expression"
            r2.<init>(r3, r1, r4, r0)
            wj.k.TYPE_FOR_GENERATED_ERROR_EXPRESSION = r2
            r1 = r18
            r3 = r19
            r4 = r20
            r18 = r23
            r19 = r24
            r20 = r25
            r23 = r28
            r24 = r29
            r25 = r30
            r28 = r33
            r29 = r34
            r30 = r35
            r33 = r38
            r34 = r39
            r35 = r40
            r38 = r43
            r39 = r44
            r40 = r45
            r43 = r48
            r44 = r49
            r45 = r50
            r48 = r53
            r49 = r54
            r50 = r55
            r55 = r58
            r53 = r59
            r58 = r62
            r59 = r63
            r62 = r66
            r63 = r67
            r66 = r70
            r67 = r71
            r70 = r74
            r71 = r75
            r74 = r78
            r75 = r79
            r78 = r82
            r79 = r83
            r82 = r86
            r83 = r87
            r54 = r16
            r16 = r21
            r21 = r26
            r26 = r31
            r31 = r36
            r36 = r41
            r41 = r46
            r46 = r51
            r51 = r56
            r56 = r60
            r60 = r64
            r64 = r68
            r68 = r72
            r72 = r76
            r76 = r80
            r80 = r84
            r84 = r2
            r2 = r17
            r17 = r22
            r22 = r27
            r27 = r32
            r32 = r37
            r37 = r42
            r42 = r47
            r47 = r52
            r52 = r57
            r57 = r61
            r61 = r65
            r65 = r69
            r69 = r73
            r73 = r77
            r77 = r81
            r81 = r85
            wj.k[] r0 = new wj.k[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84}
            wj.k.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            wj.k.$ENTRIES = r0
            return
    }

    public k(java.lang.String r1, java.lang.String r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.debugMessage = r2
            r0.isUnresolved = r4
            return
    }

    public static wj.k valueOf(java.lang.String r1) {
            java.lang.Class<wj.k> r0 = wj.k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            wj.k r1 = (wj.k) r1
            return r1
    }

    public static wj.k[] values() {
            wj.k[] r0 = wj.k.$VALUES
            java.lang.Object r0 = r0.clone()
            wj.k[] r0 = (wj.k[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.debugMessage
            return r0
    }

    public final boolean e() {
            r0 = this;
            boolean r0 = r0.isUnresolved
            return r0
    }
}
